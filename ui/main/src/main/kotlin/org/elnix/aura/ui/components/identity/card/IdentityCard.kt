package org.elnix.aura.ui.components.identity.card

import android.annotation.SuppressLint
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.sizeIn
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.contentColorFor
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.retain.retain
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontVariation
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import io.github.elnix90.shared.ui.base.components.Spacer
import io.github.elnix90.shared.ui.dragon.components.DragonIconButton
import org.elnix.aura.database.entities.AddressEntity
import org.elnix.aura.database.models.Identity
import org.elnix.aura.database.models.IdentityCardShape
import org.elnix.aura.i18n.R
import org.elnix.aura.ktx.toColor
import org.elnix.aura.ui.base.compositionlocals.LocalCardColorLerpAmount

/**
 * Display family using every variable axis of Google Sans Flex
 * (opsz, wdth, wght, ROND and slnt) with expressive OpenType features.
 */
private val IdentityCardFont = FontFamily(
    Font(
        resId = R.font.google_sans_flex,
        variationSettings = FontVariation.Settings(
            FontVariation.Setting("ROND", 100f),
            FontVariation.weight(FontWeight.Bold.weight),
            FontVariation.width(110f),
            FontVariation.Setting("slnt", -4f),
            FontVariation.Setting("opsz", 48f)
        )
    )
)

private const val IDENTITY_CARD_FONT_FEATURES = "liga, calt, ss01, lnum"

private fun identityCardTextStyle(
    base: TextStyle,
    fontSize: Int,
    lineHeight: Int
): TextStyle = base.copy(
    fontFamily = IdentityCardFont,
    fontWeight = FontWeight.Bold,
    fontSize = fontSize.sp,
    lineHeight = lineHeight.sp,
    fontFeatureSettings = IDENTITY_CARD_FONT_FEATURES
)

/**
 * A single identity preview shown in the identities list.
 *
 * The card title resolves to the full name when available, and falls back to
 * the identity label. The primary info row (name, label) is always shown,
 * while email, phone, birthdate and the address are rendered as secondary lines.
 *
 * @param identity The identity to display.
 * @param onClick Invoked when the card is tapped (typically opens the editor).
 * @param onLongClick Invoked when the card is long-pressed (typically opens the delete confirmation).
 */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@SuppressLint("LocalContextGetResourceValueCall")
@Composable
fun IdentityCard(
    identity: Identity,
    onDelete: () -> Unit,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    onLongClick: (() -> Unit)? = null
) {
    val linearInterpolationForCardsColor = LocalCardColorLerpAmount.current
    val defaultContainerColor = CardDefaults.cardColors().containerColor
    val colorScheme = MaterialTheme.colorScheme

    fun parseColor(value: String?): Color? = try {
        value?.toColor()
    } catch (_: Exception) {
        null
    }

    val backgroundColor = retain(identity.entity.color, linearInterpolationForCardsColor) {
        parseColor(identity.entity.color)?.let {
            lerp(it, defaultContainerColor, linearInterpolationForCardsColor)
        }
    }
    val secondaryColor = retain(identity.entity.colorSecondary, linearInterpolationForCardsColor) {
        parseColor(identity.entity.colorSecondary)?.let {
            lerp(it, defaultContainerColor, linearInterpolationForCardsColor)
        }
    }

    val baseContainerColor = backgroundColor ?: colorScheme.surfaceContainerHigh
    val contentColor = contentColorFor(baseContainerColor).let {
        if (it == Color.Unspecified) colorScheme.onSurface else it
    }
    val gradientColors = if (secondaryColor != null) {
        listOf(
            baseContainerColor,
            lerp(baseContainerColor, secondaryColor, 0.5f),
            secondaryColor
        )
    } else {
        listOf(
            baseContainerColor,
            lerp(baseContainerColor, colorScheme.secondaryContainer, 0.55f),
            lerp(baseContainerColor, colorScheme.primaryContainer, 0.85f)
        )
    }

    val motion = rememberInfiniteTransition(label = "identityCardMotion")
    val rotation by motion.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(tween(24000, easing = LinearEasing)),
        label = "identityCardRotation"
    )
    val pulse by motion.animateFloat(
        initialValue = 0.92f,
        targetValue = 1.08f,
        animationSpec = infiniteRepeatable(
            animation = tween(2800, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "identityCardPulse"
    )
    val drift by motion.animateFloat(
        initialValue = -10f,
        targetValue = 10f,
        animationSpec = infiniteRepeatable(
            animation = tween(3600, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "identityCardDrift"
    )

    val cardShape = IdentityCardShape.cardShape(identity.entity.cardShape).resolveShape()
    val decorShape = IdentityCardShape.decorShape(identity.entity.decorShape, identity.entity.id).resolveShape()
    val labelShape = MaterialTheme.shapes.small

    Card(
        modifier = modifier
            .fillMaxWidth()
            .combinedClickable(
                onClick = onClick,
                onLongClick = onLongClick,
            ),
        shape = cardShape,
        elevation = CardDefaults.cardElevation(6.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.Transparent,
            contentColor = contentColor
        )
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.linearGradient(colors = gradientColors)
                )
        ) {
            Box(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .offset(x = 36.dp, y = (-24).dp)
                    .size(150.dp)
                    .graphicsLayer {
                        rotationZ = rotation
                        scaleX = pulse
                        scaleY = pulse
                        translationY = drift
                    }
                    .background(colorScheme.tertiary.copy(alpha = 0.28f), decorShape)
            )
            Box(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .offset(x = (-30).dp, y = 28.dp)
                    .size(120.dp)
                    .graphicsLayer {
                        rotationZ = -rotation * 0.8f
                        scaleX = pulse
                        scaleY = pulse
                        translationY = -drift
                    }
                    .background(colorScheme.primary.copy(alpha = 0.22f), decorShape)
            )

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .size(56.dp)
                            .graphicsLayer {
                                rotationZ = drift * 0.25f
                                scaleX = pulse
                                scaleY = pulse
                            }
                            .background(colorScheme.primaryContainer, decorShape)
                    ) {
                        Text(
                            text = identityInitials(identity),
                            style = identityCardTextStyle(
                                base = MaterialTheme.typography.titleLargeEmphasized,
                                fontSize = 22,
                                lineHeight = 26
                            ),
                            color = colorScheme.onPrimaryContainer
                        )
                    }

                    Column(modifier = Modifier.weight(1f)) {
                        IdentityCardTitle(identity, contentColor)

                        identity.entity.label?.let { label ->
                            Spacer(6.dp)
                            Surface(
                                shape = labelShape,
                                color = colorScheme.primary.copy(alpha = 0.9f),
                                contentColor = colorScheme.onPrimary
                            ) {
                                Text(
                                    text = label,
                                    style = identityCardTextStyle(
                                        base = MaterialTheme.typography.labelLargeEmphasized,
                                        fontSize = 14,
                                        lineHeight = 18
                                    ),
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                                )
                            }
                        }
                    }
                }

                identity.email?.email?.let { email ->
                    Spacer(12.dp)
                    IdentityCardLine(
                        icon = R.drawable.alternate_email,
                        text = email,
                        contentColor = contentColor,
                        iconBackground = colorScheme.surface.copy(alpha = 0.55f),
                        pillShape = labelShape
                    )
                }

                identity.phone?.phone?.let { phone ->
                    Spacer(8.dp)
                    IdentityCardLine(
                        icon = R.drawable.android_cell_5,
                        text = phone,
                        contentColor = contentColor,
                        iconBackground = colorScheme.surface.copy(alpha = 0.55f),
                        pillShape = labelShape
                    )
                }

                identity.birthdate?.birthdate?.let { birthdate ->
                    Spacer(8.dp)
                    IdentityCardLine(
                        icon = R.drawable.cake,
                        text = birthdate,
                        contentColor = contentColor,
                        iconBackground = colorScheme.surface.copy(alpha = 0.55f),
                        pillShape = labelShape
                    )
                }

                identity.address?.let { address ->
                    val summary = address.summary()
                    if (summary != null) {
                        Spacer(8.dp)
                        IdentityCardLine(
                            icon = R.drawable.home,
                            text = summary,
                            contentColor = contentColor,
                            iconBackground = colorScheme.surface.copy(alpha = 0.55f),
                            pillShape = labelShape
                        )
                    }
                }

                Spacer(8.dp)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.End,
                ) {
                    DragonIconButton(
                        icon = R.drawable.delete_forever,
                        contentDescription = R.string.delete_identity,
                        isCancel = true,
                        onClick = onDelete
                    )
                }
            }
        }
    }
}

@Composable
private fun IdentityCardTitle(identity: Identity, contentColor: Color) {
    val fullName = listOfNotNull(identity.name?.name, identity.surname?.surname)
        .joinToString(separator = " ")

    Text(
        text = fullName.ifBlank { identity.entity.label ?: stringResource(R.string.identity_label) },
        style = identityCardTextStyle(
            base = MaterialTheme.typography.headlineMediumEmphasized,
            fontSize = 30,
            lineHeight = 34
        ),
        color = contentColor,
        maxLines = 2,
        overflow = TextOverflow.Ellipsis
    )
}

@Composable
private fun IdentityCardLine(
    icon: Int,
    text: String,
    contentColor: Color,
    iconBackground: Color,
    pillShape: androidx.compose.ui.graphics.Shape,
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(32.dp)
                .background(iconBackground, pillShape)
        ) {
            Icon(
                painter = painterResource(icon),
                contentDescription = null,
                tint = contentColor.copy(alpha = 0.85f),
                modifier = Modifier.sizeIn(maxHeight = 18.dp, maxWidth = 18.dp),
            )
        }
        Text(
            text = text,
            style = identityCardTextStyle(
                base = MaterialTheme.typography.titleMedium,
                fontSize = 16,
                lineHeight = 22
            ),
            color = contentColor,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

private fun identityInitials(identity: Identity): String {
    val parts = listOfNotNull(identity.name?.name, identity.surname?.surname)
        .map { it.trim() }
        .filter { it.isNotEmpty() }
    if (parts.isNotEmpty()) {
        return parts.take(2).map { it.first().uppercaseChar() }.joinToString("")
    }
    val fallback = identity.entity.label?.trim().orEmpty()
    return if (fallback.isNotEmpty()) fallback.take(2).uppercase() else "?"
}

/**
 * Builds a single line address summary, e.g. "street houseNumber, postalCode city".
 * Returns null when every field is blank.
 */
internal fun AddressEntity.summary(): String? =
    listOfNotNull(
        listOfNotNull(street, houseNumber).joinToString(separator = " ").ifBlank { null },
        listOfNotNull(postalCode, city).joinToString(separator = " ").ifBlank { null },
        country?.takeIf { it.isNotBlank() },
    ).filter { it.isNotBlank() }
        .joinToString(separator = ", ")
        .takeIf { it.isNotEmpty() }
