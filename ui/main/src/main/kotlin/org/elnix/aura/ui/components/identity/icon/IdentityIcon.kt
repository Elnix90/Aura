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
import androidx.compose.ui.graphics.asAndroidBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.palette.graphics.Palette
import com.google.android.material.color.MaterialColors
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
    val color: Color,
) {
    val value: String get() = "$ICON_BRAND_PREFIX$id"

    fun matches(query: String): Boolean {
        if (query.isBlank()) return true
        val needle = query.trim().lowercase()
        return name.lowercase().contains(needle) || id.contains(needle) || tags.lowercase().contains(needle)
    }
}

internal val brandIcons: List<BrandIcon> = listOf(
    BrandIcon("airfrance", R.drawable.ic_brand_airfrance, "Air France", "avion, vol, voyage, transport", Color(0xFF1D3C8C)),
    BrandIcon("aldinord", R.drawable.ic_brand_aldinord, "Aldi Nord", "courses, supermarché, alimentation", Color(0xFF1B3F8B)),
    BrandIcon("aliexpress", R.drawable.ic_brand_aliexpress, "AliExpress", "achat, magasin, en ligne", Color(0xFFFF4747)),
    BrandIcon("amazon", R.drawable.ic_brand_amazon, "Amazon", "achat, magasin, en ligne, livraison", Color(0xFFFF9900)),
    BrandIcon("apple", R.drawable.ic_brand_apple, "Apple", "informatique, marque, technologie", Color(0xFFA2AAAD)),
    BrandIcon("auchan", R.drawable.ic_brand_auchan, "Auchan", "courses, hypermarché, alimentation", Color(0xFFE4002B)),
    BrandIcon("boulanger", R.drawable.ic_brand_boulanger, "Boulanger", "électroménager, magasin, technologie", Color(0xFFFF6900)),
    BrandIcon("burgerking", R.drawable.ic_brand_burgerking, "Burger King", "restaurant, restauration, burger", Color(0xFFF5820B)),
    BrandIcon("carrefour", R.drawable.ic_brand_carrefour, "Carrefour", "courses, supermarché, alimentation", Color(0xFF004E9F)),
    BrandIcon("castorama", R.drawable.ic_brand_castorama, "Castorama", "bricolage, magasin, maison", Color(0xFFF7A600)),
    BrandIcon("cora", R.drawable.ic_brand_cora, "Cora", "courses, hypermarché, alimentation", Color(0xFFE4002B)),
    BrandIcon("darty", R.drawable.ic_brand_darty, "Darty", "électroménager, magasin, technologie", Color(0xFFE4002B)),
    BrandIcon("deliveroo", R.drawable.ic_brand_deliveroo, "Deliveroo", "livraison, restaurant, repas", Color(0xFF00CCBC)),
    BrandIcon("dhl", R.drawable.ic_brand_dhl, "DHL", "livraison, colis, transport", Color(0xFFFFCC00)),
    BrandIcon("dior", R.drawable.ic_brand_dior, "Dior", "mode, luxe, parfum, magasin", Color(0xFFB59A6A)),
    BrandIcon("discord", R.drawable.ic_brand_discord, "Discord", "discussion, gaming, communauté", Color(0xFF5865F2)),
    BrandIcon("fedex", R.drawable.ic_brand_fedex, "FedEx", "livraison, colis, transport", Color(0xFF4D148C)),
    BrandIcon("fnac", R.drawable.ic_brand_fnac, "Fnac", "culture, magasin, électronique", Color(0xFFE8B700)),
    BrandIcon("franprix", R.drawable.ic_brand_franprix, "Franprix", "courses, supermarché, alimentation", Color(0xFFE30613)),
    BrandIcon("google", R.drawable.ic_brand_google, "Google", "recherche, technologie, internet", Color(0xFF4285F4)),
    BrandIcon("grandfrais", R.drawable.ic_brand_grandfrais, "Grand Frais", "courses, alimentation, primeur", Color(0xFF5B8C2A)),
    BrandIcon("huawei", R.drawable.ic_brand_huawei, "Huawei", "technologie, téléphone, informatique", Color(0xFFCE0E2D)),
    BrandIcon("ikea", R.drawable.ic_brand_ikea, "IKEA", "meuble, maison, magasin", Color(0xFF0058A3)),
    BrandIcon("instagram", R.drawable.ic_brand_instagram, "Instagram", "réseau social, photo, partage", Color(0xFFE4405F)),
    BrandIcon("intermarche", R.drawable.ic_brand_intermarche, "Intermarché", "courses, supermarché, alimentation", Color(0xFFE30613)),
    BrandIcon("kfc", R.drawable.ic_brand_kfc, "KFC", "restaurant, restauration, poulet", Color(0xFFE4002B)),
    BrandIcon("leroymerlin", R.drawable.ic_brand_leroymerlin, "Leroy Merlin", "bricolage, magasin, maison", Color(0xFF78BE20)),
    BrandIcon("lg", R.drawable.ic_brand_lg, "LG", "technologie, électroménager, informatique", Color(0xFFA50034)),
    BrandIcon("lidl", R.drawable.ic_brand_lidl, "Lidl", "courses, supermarché, alimentation", Color(0xFF0050AA)),
    BrandIcon("mcdonalds", R.drawable.ic_brand_mcdonalds, "McDonald's", "restaurant, restauration, burger", Color(0xFFDA291C)),
    BrandIcon("monoprix", R.drawable.ic_brand_monoprix, "Monoprix", "courses, magasin, alimentation", Color(0xFFE4002B)),
    BrandIcon("netflix", R.drawable.ic_brand_netflix, "Netflix", "streaming, film, série", Color(0xFFE50914)),
    BrandIcon("orange", R.drawable.ic_brand_orange, "Orange", "téléphone, internet, opérateur", Color(0xFFFF7900)),
    BrandIcon("peugeot", R.drawable.ic_brand_peugeot, "Peugeot", "voiture, automobile, transport", Color(0xFF0063A6)),
    BrandIcon("picardsurgeles", R.drawable.ic_brand_picardsurgeles, "Picard", "courses, surgelés, alimentation", Color(0xFF0072BC)),
    BrandIcon("playstation", R.drawable.ic_brand_playstation, "PlayStation", "jeu, console, gaming", Color(0xFF0070D1)),
    BrandIcon("primevideo", R.drawable.ic_brand_primevideo, "Prime Video", "streaming, film, série", Color(0xFF00A8E1)),
    BrandIcon("renault", R.drawable.ic_brand_renault, "Renault", "voiture, automobile, transport", Color(0xFFC9A900)),
    BrandIcon("samsung", R.drawable.ic_brand_samsung, "Samsung", "technologie, téléphone, informatique", Color(0xFF1428A0)),
    BrandIcon("snapchat", R.drawable.ic_brand_snapchat, "Snapchat", "réseau social, message, photo", Color(0xFFE6C700)),
    BrandIcon("sncf", R.drawable.ic_brand_sncf, "SNCF", "train, transport, voyage", Color(0xFFCA0939)),
    BrandIcon("sony", R.drawable.ic_brand_sony, "Sony", "technologie, jeu, musique", Color(0xFF8C8C8C)),
    BrandIcon("spotify", R.drawable.ic_brand_spotify, "Spotify", "musique, streaming, audio", Color(0xFF1DB954)),
    BrandIcon("starbucks", R.drawable.ic_brand_starbucks, "Starbucks", "café, restaurant, boisson", Color(0xFF006241)),
    BrandIcon("steam", R.drawable.ic_brand_steam, "Steam", "jeu, gaming, ordinateur", Color(0xFF66C0F4)),
    BrandIcon("telegram", R.drawable.ic_brand_telegram, "Telegram", "message, discussion, discussion", Color(0xFF26A5E4)),
    BrandIcon("tiktok", R.drawable.ic_brand_tiktok, "TikTok", "réseau social, vidéo, partage", Color(0xFFFE2C55)),
    BrandIcon("twitch", R.drawable.ic_brand_twitch, "Twitch", "streaming, jeu, vidéo", Color(0xFF9146FF)),
    BrandIcon("uber", R.drawable.ic_brand_uber, "Uber", "transport, voiture, livraison", Color(0xFF7A7A7A)),
    BrandIcon("ubereats", R.drawable.ic_brand_ubereats, "Uber Eats", "livraison, restaurant, repas", Color(0xFF06C167)),
    BrandIcon("ups", R.drawable.ic_brand_ups, "UPS", "livraison, colis, transport", Color(0xFF8B5A2B)),
    BrandIcon("vinted", R.drawable.ic_brand_vinted, "Vinted", "mode, vêtements, vente", Color(0xFF007782)),
    BrandIcon("whatsapp", R.drawable.ic_brand_whatsapp, "WhatsApp", "message, discussion, téléphone", Color(0xFF25D366)),
    BrandIcon("xiaomi", R.drawable.ic_brand_xiaomi, "Xiaomi", "technologie, téléphone, informatique", Color(0xFFFF6900)),
    BrandIcon("youtube", R.drawable.ic_brand_youtube, "YouTube", "vidéo, streaming, partage", Color(0xFFFF0000)),
    BrandIcon("zalando", R.drawable.ic_brand_zalando, "Zalando", "mode, vêtements, magasin", Color(0xFFFF6900)),
)

internal fun brandIconFor(value: String?): BrandIcon? {
    if (value == null || !value.startsWith(ICON_BRAND_PREFIX)) return null
    val id = value.removePrefix(ICON_BRAND_PREFIX)
    return brandIcons.firstOrNull { it.id == id }
}

internal data class IconTonalColors(
    val container: Color,
    val content: Color,
)

internal fun iconTonalColors(seed: Color, themePrimary: Color, isLight: Boolean): IconTonalColors {
    val harmonized = MaterialColors.harmonize(seed.toArgb(), themePrimary.toArgb())
    val roles = MaterialColors.getColorRoles(harmonized, isLight)

    fun argbColor(argb: Int): Color = Color(argb.toLong() and 0xFFFFFFFFL)
    return IconTonalColors(
        container = argbColor(roles.accentContainer),
        content = argbColor(roles.accent),
    )
}

@Composable
internal fun rememberIconTonalColors(seed: Color): IconTonalColors {
    val colorScheme = MaterialTheme.colorScheme
    val isLight = colorScheme.surface.luminance() >= 0.5f
    return remember(seed, colorScheme.primary, isLight) {
        iconTonalColors(seed, colorScheme.primary, isLight)
    }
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

private fun extractIconSeedColor(bitmap: Bitmap): Color? {
    val palette = runCatching { Palette.from(bitmap).generate() }.getOrNull() ?: return null
    val swatch = palette.vibrantSwatch
        ?: palette.mutedSwatch
        ?: palette.dominantSwatch
        ?: palette.swatches.firstOrNull()
        ?: return null
    return Color(swatch.rgb.toLong() and 0xFFFFFFFFL)
}

@Composable
internal fun rememberCustomIconSeedColor(icon: String?): Color? {
    val custom = rememberCustomIcon(icon)
    return remember(custom) {
        custom?.asAndroidBitmap()?.let(::extractIconSeedColor)
    }
}

@Composable
internal fun rememberIdentityIconColors(icon: String?): IconTonalColors {
    val colorScheme = MaterialTheme.colorScheme
    val brand = brandIconFor(icon)
    val customSeed = rememberCustomIconSeedColor(icon)
    val custom = icon?.startsWith(ICON_CUSTOM_PREFIX) == true
    val fallbackSeed = if (custom) colorScheme.secondary else colorScheme.primary
    return rememberIconTonalColors(brand?.color ?: customSeed ?: fallbackSeed)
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
