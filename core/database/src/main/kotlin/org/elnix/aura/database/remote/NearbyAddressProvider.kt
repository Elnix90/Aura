package org.elnix.aura.database.remote

import android.annotation.SuppressLint
import android.content.Context
import android.location.Location
import android.location.LocationManager
import androidx.core.content.ContextCompat
import androidx.core.location.LocationManagerCompat
import androidx.core.os.CancellationSignal
import androidx.core.util.Consumer
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeoutOrNull
import kotlinx.serialization.Serializable
import okhttp3.OkHttpClient
import okhttp3.Request
import org.elnix.aura.base.json
import org.elnix.aura.database.models.AddressData
import java.net.URLEncoder
import java.util.concurrent.TimeUnit
import javax.inject.Inject
import javax.inject.Singleton
import kotlin.coroutines.resume

/**
 * Result of a "random address near me" request, so the UI can react to the
 * exact failure reason instead of guessing.
 */
public sealed class NearbyAddressResult {
    public data class Success(
        val address: AddressData,
        val distanceMeters: Double,
    ) : NearbyAddressResult()

    public data object LocationUnavailable : NearbyAddressResult()

    public data object LocationDisabled : NearbyAddressResult()

    public data object NoAddressFound : NearbyAddressResult()

    public data object ServiceUnreachable : NearbyAddressResult()
}

@Serializable
internal data class OverpassResponse(
    val elements: List<OverpassElement> = emptyList()
)

@Serializable
internal data class OverpassElement(
    val lat: Double? = null,
    val lon: Double? = null,
    val center: OverpassCenter? = null,
    val tags: Map<String, String> = emptyMap(),
) {
    fun point(): OverpassCenter? {
        val resolved = center ?: if (lat != null && lon != null) OverpassCenter(lat, lon) else null
        return resolved?.takeIf { it.lat != 0.0 && it.lon != 0.0 }
    }
}

@Serializable
internal data class OverpassCenter(
    val lat: Double = 0.0,
    val lon: Double = 0.0
)

@Serializable
internal data class NominatimResponse(
    val address: NominatimAddress? = null,
    val displayName: String? = null,
)

@Serializable
internal data class NominatimAddress(
    val road: String? = null,
    val houseNumber: String? = null,
    val city: String? = null,
    val town: String? = null,
    val village: String? = null,
    val hamlet: String? = null,
    val suburb: String? = null,
    val postcode: String? = null,
    val state: String? = null,
    val country: String? = null,
)

/**
 * Finds a random addressed building or house around the device location using
 * the free OpenStreetMap services.
 *
 * An OpenStreetMap element carrying both `addr:housenumber` and `addr:street`
 * is picked from the Overpass API inside the requested radius, then its point
 * is reverse geocoded with Nominatim to fill any missing address components.
 * Every call happens on [Dispatchers.IO].
 */
@Singleton
public class NearbyAddressProvider
    @Inject
    constructor(
        @ApplicationContext private val ctx: Context,
    ) {
        private val client = OkHttpClient.Builder()
            .connectTimeout(15, TimeUnit.SECONDS)
            .readTimeout(15, TimeUnit.SECONDS)
            .build()

        public suspend fun randomNearbyAddress(radiusMeters: Int): NearbyAddressResult =
            withContext(Dispatchers.IO) {
                val locationManager = ctx.getSystemService(Context.LOCATION_SERVICE) as? LocationManager
                    ?: return@withContext NearbyAddressResult.LocationUnavailable
                if (!LocationManagerCompat.isLocationEnabled(locationManager)) {
                    return@withContext NearbyAddressResult.LocationDisabled
                }

                val location = currentLocation()
                    ?: return@withContext NearbyAddressResult.LocationUnavailable

                val element = randomAddressedElement(location, radiusMeters)
                    ?: return@withContext NearbyAddressResult.NoAddressFound
                val point = element.point()
                    ?: return@withContext NearbyAddressResult.NoAddressFound
                val fallback = reverseGeocode(point)
                val address = buildOsmAddress(element.tags, fallback)
                    ?: return@withContext NearbyAddressResult.NoAddressFound

                val placeLocation = Location("").apply {
                    latitude = point.lat
                    longitude = point.lon
                }
                NearbyAddressResult.Success(
                    address = address,
                    distanceMeters = location.distanceTo(placeLocation).toDouble(),
                )
            }

        /**
         * Returns a fresh fix from the network or GPS provider, falling back to
         * the latest cached location when no active fix arrives in time.
         */
        @SuppressLint("MissingPermission")
        private suspend fun currentLocation(): Location? {
            val manager = ctx.getSystemService(Context.LOCATION_SERVICE) as? LocationManager
                ?: return null
            val providers = listOf(LocationManager.NETWORK_PROVIDER, LocationManager.GPS_PROVIDER)
                .filter { provider -> runCatching { manager.isProviderEnabled(provider) }.getOrDefault(false) }

            for (provider in providers) {
                val fresh = withTimeoutOrNull(LOCATION_TIMEOUT_MS) {
                    requestCurrentLocation(manager, provider)
                }?.takeIf { it.latitude != 0.0 && it.longitude != 0.0 }
                if (fresh != null) return fresh
            }
            return lastKnownLocation(manager)
        }

        @SuppressLint("MissingPermission")
        private suspend fun requestCurrentLocation(
            manager: LocationManager,
            provider: String,
        ): Location? = suspendCancellableCoroutine { continuation ->
            val cancellationSignal = CancellationSignal()
            continuation.invokeOnCancellation { cancellationSignal.cancel() }
            try {
                LocationManagerCompat.getCurrentLocation(
                    manager,
                    provider,
                    cancellationSignal,
                    ContextCompat.getMainExecutor(ctx),
                    Consumer { location ->
                        if (continuation.isActive) continuation.resume(location)
                    },
                )
            } catch (_: SecurityException) {
                if (continuation.isActive) continuation.resume(null)
            }
        }

        private fun lastKnownLocation(manager: LocationManager): Location? {
            var best: Location? = null
            for (provider in listOf(LocationManager.GPS_PROVIDER, LocationManager.NETWORK_PROVIDER)) {
                runCatching { manager.getLastKnownLocation(provider) }
                    .getOrNull()
                    ?.takeIf { it.latitude != 0.0 && it.longitude != 0.0 }
                    ?.let { candidate ->
                        if (best == null || candidate.time > best.time) {
                            best = candidate
                        }
                    }
            }
            return best
        }

        private fun randomAddressedElement(location: Location, radiusMeters: Int): OverpassElement? {
            val query =
                """
                [out:json];
                nwr["addr:housenumber"]["addr:street"]
                  (around:$radiusMeters,${location.latitude},${location.longitude});
                out center 300;
                """.trimIndent()
            val url = "https://overpass-api.de/api/interpreter?data=${URLEncoder.encode(query, "UTF-8")}"

            val body = get(url) ?: return null
            val response = runCatching { json.decodeFromString<OverpassResponse>(body) }.getOrNull()
                ?: return null

            return response.elements
                .filter {
                    !it.tags["addr:housenumber"].isNullOrBlank() &&
                        !it.tags["addr:street"].isNullOrBlank() &&
                        it.point() != null
                }
                .randomOrNull()
        }

        private fun reverseGeocode(point: OverpassCenter): AddressData? {
            val url = buildString {
                append("https://nominatim.openstreetmap.org/reverse")
                append("?format=jsonv2&zoom=18&addressdetails=1")
                append("&lat=${point.lat}&lon=${point.lon}")
            }
            val body = get(url) ?: return null
            val address = runCatching { json.decodeFromString<NominatimResponse>(body) }.getOrNull()
                ?.address ?: return null

            return AddressData(
                street = address.road,
                houseNumber = address.houseNumber,
                city = listOfNotNull(address.city, address.town, address.village, address.hamlet)
                    .firstOrNull(),
                postalCode = address.postcode,
                state = address.state,
                country = address.country,
                additionalInfo = listOfNotNull(address.suburb).firstOrNull(),
            )
        }

        private companion object {
            const val LOCATION_TIMEOUT_MS = 8_000L
        }

        private fun get(url: String): String? = runCatching {
            val request = Request.Builder()
                .url(url)
                .header("User-Agent", "Aura/1.0 (disposable-identity-generator)")
                .header("Accept-Language", "en")
                .build()
            client.newCall(request).execute().use { response ->
                if (!response.isSuccessful) {
                    return@use null
                }
                response.body?.string()
            }
        }.getOrNull()
    }

internal fun buildOsmAddress(tags: Map<String, String>, reverse: AddressData?): AddressData? {
    val houseNumber = tags["addr:housenumber"]?.trim().orEmpty()
    if (houseNumber.isEmpty()) return null

    fun tag(key: String): String? = tags[key]?.trim()?.takeIf { it.isNotEmpty() }
    return AddressData(
        street = tag("addr:street") ?: reverse?.street,
        houseNumber = houseNumber,
        city = tag("addr:city") ?: reverse?.city,
        postalCode = tag("addr:postcode") ?: reverse?.postalCode,
        state = tag("addr:state") ?: reverse?.state,
        country = tag("addr:country") ?: reverse?.country,
        additionalInfo = reverse?.additionalInfo,
    )
}
