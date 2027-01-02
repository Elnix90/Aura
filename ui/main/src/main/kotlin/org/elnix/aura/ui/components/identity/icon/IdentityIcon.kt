package org.elnix.aura.ui.components.identity.icon

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Canvas
import android.graphics.Paint
import android.net.Uri
import android.util.Base64
import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import org.elnix.aura.i18n.R
import java.io.ByteArrayOutputStream
import kotlin.math.max

internal const val ICON_BRAND_PREFIX = "brand:"
internal const val ICON_CUSTOM_PREFIX = "custom:"
private const val CUSTOM_ICON_SIZE = 128

internal data class BrandIcon(
    val id: String,
    @DrawableRes val resId: Int,
    val name: String,
    val tags: String,
) {
    val value: String get() = "$ICON_BRAND_PREFIX$id"

    fun matches(query: String): Boolean {
        if (query.isBlank()) return true
        val needle = query.trim().lowercase()
        return name.lowercase().contains(needle) || id.contains(needle) || tags.lowercase().contains(needle)
    }
}

internal val brandIcons: List<BrandIcon> = listOf(
    BrandIcon("airfrance", R.drawable.ic_brand_airfrance, "Air France", "avion, vol, voyage, transport"),
    BrandIcon("aldinord", R.drawable.ic_brand_aldinord, "Aldi Nord", "courses, supermarché, alimentation"),
    BrandIcon("aliexpress", R.drawable.ic_brand_aliexpress, "AliExpress", "achat, magasin, en ligne"),
    BrandIcon("amazon", R.drawable.ic_brand_amazon, "Amazon", "achat, magasin, en ligne, livraison"),
    BrandIcon("apple", R.drawable.ic_brand_apple, "Apple", "informatique, marque, technologie"),
    BrandIcon("auchan", R.drawable.ic_brand_auchan, "Auchan", "courses, hypermarché, alimentation"),
    BrandIcon("boulanger", R.drawable.ic_brand_boulanger, "Boulanger", "électroménager, magasin, technologie"),
    BrandIcon("burgerking", R.drawable.ic_brand_burgerking, "Burger King", "restaurant, restauration, burger"),
    BrandIcon("carrefour", R.drawable.ic_brand_carrefour, "Carrefour", "courses, supermarché, alimentation"),
    BrandIcon("castorama", R.drawable.ic_brand_castorama, "Castorama", "bricolage, magasin, maison"),
    BrandIcon("cora", R.drawable.ic_brand_cora, "Cora", "courses, hypermarché, alimentation"),
    BrandIcon("darty", R.drawable.ic_brand_darty, "Darty", "électroménager, magasin, technologie"),
    BrandIcon("deliveroo", R.drawable.ic_brand_deliveroo, "Deliveroo", "livraison, restaurant, repas"),
    BrandIcon("dhl", R.drawable.ic_brand_dhl, "DHL", "livraison, colis, transport"),
    BrandIcon("dior", R.drawable.ic_brand_dior, "Dior", "mode, luxe, parfum, magasin"),
    BrandIcon("discord", R.drawable.ic_brand_discord, "Discord", "discussion, gaming, communauté"),
    BrandIcon("fedex", R.drawable.ic_brand_fedex, "FedEx", "livraison, colis, transport"),
    BrandIcon("fnac", R.drawable.ic_brand_fnac, "Fnac", "culture, magasin, électronique"),
    BrandIcon("franprix", R.drawable.ic_brand_franprix, "Franprix", "courses, supermarché, alimentation"),
    BrandIcon("google", R.drawable.ic_brand_google, "Google", "recherche, technologie, internet"),
    BrandIcon("grandfrais", R.drawable.ic_brand_grandfrais, "Grand Frais", "courses, alimentation, primeur"),
    BrandIcon("huawei", R.drawable.ic_brand_huawei, "Huawei", "technologie, téléphone, informatique"),
    BrandIcon("ikea", R.drawable.ic_brand_ikea, "IKEA", "meuble, maison, magasin"),
    BrandIcon("instagram", R.drawable.ic_brand_instagram, "Instagram", "réseau social, photo, partage"),
    BrandIcon("intermarche", R.drawable.ic_brand_intermarche, "Intermarché", "courses, supermarché, alimentation"),
    BrandIcon("kfc", R.drawable.ic_brand_kfc, "KFC", "restaurant, restauration, poulet"),
    BrandIcon("leroymerlin", R.drawable.ic_brand_leroymerlin, "Leroy Merlin", "bricolage, magasin, maison"),
    BrandIcon("lg", R.drawable.ic_brand_lg, "LG", "technologie, électroménager, informatique"),
    BrandIcon("lidl", R.drawable.ic_brand_lidl, "Lidl", "courses, supermarché, alimentation"),
    BrandIcon("mcdonalds", R.drawable.ic_brand_mcdonalds, "McDonald's", "restaurant, restauration, burger"),
    BrandIcon("monoprix", R.drawable.ic_brand_monoprix, "Monoprix", "courses, magasin, alimentation"),
    BrandIcon("netflix", R.drawable.ic_brand_netflix, "Netflix", "streaming, film, série"),
    BrandIcon("orange", R.drawable.ic_brand_orange, "Orange", "téléphone, internet, opérateur"),
    BrandIcon("peugeot", R.drawable.ic_brand_peugeot, "Peugeot", "voiture, automobile, transport"),
    BrandIcon("picardsurgeles", R.drawable.ic_brand_picardsurgeles, "Picard", "courses, surgelés, alimentation"),
    BrandIcon("playstation", R.drawable.ic_brand_playstation, "PlayStation", "jeu, console, gaming"),
    BrandIcon("primevideo", R.drawable.ic_brand_primevideo, "Prime Video", "streaming, film, série"),
    BrandIcon("renault", R.drawable.ic_brand_renault, "Renault", "voiture, automobile, transport"),
    BrandIcon("samsung", R.drawable.ic_brand_samsung, "Samsung", "technologie, téléphone, informatique"),
    BrandIcon("snapchat", R.drawable.ic_brand_snapchat, "Snapchat", "réseau social, message, photo"),
    BrandIcon("sncf", R.drawable.ic_brand_sncf, "SNCF", "train, transport, voyage"),
    BrandIcon("sony", R.drawable.ic_brand_sony, "Sony", "technologie, jeu, musique"),
    BrandIcon("spotify", R.drawable.ic_brand_spotify, "Spotify", "musique, streaming, audio"),
    BrandIcon("starbucks", R.drawable.ic_brand_starbucks, "Starbucks", "café, restaurant, boisson"),
    BrandIcon("steam", R.drawable.ic_brand_steam, "Steam", "jeu, gaming, ordinateur"),
    BrandIcon("telegram", R.drawable.ic_brand_telegram, "Telegram", "message, discussion, discussion"),
    BrandIcon("tiktok", R.drawable.ic_brand_tiktok, "TikTok", "réseau social, vidéo, partage"),
    BrandIcon("twitch", R.drawable.ic_brand_twitch, "Twitch", "streaming, jeu, vidéo"),
    BrandIcon("uber", R.drawable.ic_brand_uber, "Uber", "transport, voiture, livraison"),
    BrandIcon("ubereats", R.drawable.ic_brand_ubereats, "Uber Eats", "livraison, restaurant, repas"),
    BrandIcon("ups", R.drawable.ic_brand_ups, "UPS", "livraison, colis, transport"),
    BrandIcon("vinted", R.drawable.ic_brand_vinted, "Vinted", "mode, vêtements, vente"),
    BrandIcon("whatsapp", R.drawable.ic_brand_whatsapp, "WhatsApp", "message, discussion, téléphone"),
    BrandIcon("xiaomi", R.drawable.ic_brand_xiaomi, "Xiaomi", "technologie, téléphone, informatique"),
    BrandIcon("youtube", R.drawable.ic_brand_youtube, "YouTube", "vidéo, streaming, partage"),
    BrandIcon("zalando", R.drawable.ic_brand_zalando, "Zalando", "mode, vêtements, magasin"),
)

internal fun brandIconFor(value: String?): BrandIcon? {
    if (value == null || !value.startsWith(ICON_BRAND_PREFIX)) return null
    val id = value.removePrefix(ICON_BRAND_PREFIX)
    return brandIcons.firstOrNull { it.id == id }
}

internal fun identityIconInitials(name: String?, surname: String?, label: String?): String {
    val parts = listOfNotNull(name, surname)
        .map { it.trim() }
        .filter { it.isNotEmpty() }
    if (parts.isNotEmpty()) {
        return parts.take(2).map { it.first().uppercaseChar() }.joinToString("")
    }
    val fallback = label?.trim().orEmpty()
    return if (fallback.isNotEmpty()) fallback.take(2).uppercase() else "?"
}

@Composable
internal fun rememberCustomIcon(icon: String?): ImageBitmap? = remember(icon) {
    if (icon == null || !icon.startsWith(ICON_CUSTOM_PREFIX)) return@remember null
    runCatching {
        val bytes = Base64.decode(icon.removePrefix(ICON_CUSTOM_PREFIX), Base64.DEFAULT)
        BitmapFactory.decodeByteArray(bytes, 0, bytes.size)?.asImageBitmap()
    }.getOrNull()
}

@Composable
internal fun IdentityIcon(
    icon: String?,
    initials: String,
    contentColor: Color,
    modifier: Modifier = Modifier,
) {
    val custom = rememberCustomIcon(icon)
    val brand = brandIconFor(icon)
    when {
        custom != null -> Image(
            bitmap = custom,
            contentDescription = null,
            contentScale = ContentScale.Fit,
            modifier = modifier,
        )

        brand != null -> Icon(
            painter = painterResource(brand.resId),
            contentDescription = brand.name,
            tint = contentColor,
            modifier = modifier,
        )

        !icon.isNullOrBlank() && custom == null && brand == null -> Text(
            text = initials,
            color = contentColor,
            style = MaterialTheme.typography.titleLargeEmphasized,
        )

        else -> Text(
            text = initials,
            color = contentColor,
            style = MaterialTheme.typography.titleLargeEmphasized,
        )
    }
}

internal fun importCustomIcon(ctx: Context, uri: Uri): String? = runCatching {
    val resolver = ctx.contentResolver
    val bounds = BitmapFactory.Options().apply { inJustDecodeBounds = true }
    resolver.openInputStream(uri)?.use { BitmapFactory.decodeStream(it, null, bounds) }
    if (bounds.outWidth <= 0 || bounds.outHeight <= 0) return null

    var sampleSize = 1
    while (bounds.outWidth / sampleSize > CUSTOM_ICON_SIZE || bounds.outHeight / sampleSize > CUSTOM_ICON_SIZE) {
        sampleSize *= 2
    }
    val options = BitmapFactory.Options().apply { inSampleSize = sampleSize }
    val decoded = resolver.openInputStream(uri)?.use { BitmapFactory.decodeStream(it, null, options) } ?: return null

    val maxSide = max(decoded.width, decoded.height).coerceAtLeast(1)
    val scale = CUSTOM_ICON_SIZE.toFloat() / maxSide
    val drawnWidth = (decoded.width * scale).toInt().coerceAtLeast(1)
    val drawnHeight = (decoded.height * scale).toInt().coerceAtLeast(1)
    val output = Bitmap.createBitmap(CUSTOM_ICON_SIZE, CUSTOM_ICON_SIZE, Bitmap.Config.ARGB_8888)
    val canvas = Canvas(output)
    canvas.drawBitmap(
        decoded,
        null,
        android.graphics.Rect(
            (CUSTOM_ICON_SIZE - drawnWidth) / 2,
            (CUSTOM_ICON_SIZE - drawnHeight) / 2,
            (CUSTOM_ICON_SIZE + drawnWidth) / 2,
            (CUSTOM_ICON_SIZE + drawnHeight) / 2,
        ),
        Paint(Paint.ANTI_ALIAS_FLAG or Paint.FILTER_BITMAP_FLAG),
    )
    val stream = ByteArrayOutputStream()
    output.compress(Bitmap.CompressFormat.PNG, 100, stream)
    "$ICON_CUSTOM_PREFIX${Base64.encodeToString(stream.toByteArray(), Base64.NO_WRAP)}"
}.getOrNull()
