@file:OptIn(
    androidx.compose.material3.ExperimentalMaterial3Api::class,
    androidx.compose.material3.ExperimentalMaterial3ExpressiveApi::class,
)

package org.elnix.aura.ui.components.identity.icon

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialShapes
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.contentColorFor
import androidx.compose.material3.toShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.graphics.shapes.RoundedPolygon
import io.github.elnix90.shared.theme.AppObjectsColors
import io.github.elnix90.shared.ui.dragon.components.DragonSettingsGroup
import org.elnix.aura.i18n.R

private val nonSpikyShapes: List<RoundedPolygon> = listOf(
    MaterialShapes.Cookie4Sided,
    MaterialShapes.Cookie6Sided,
    MaterialShapes.Cookie7Sided,
    MaterialShapes.Cookie9Sided,
    MaterialShapes.Cookie12Sided,
    MaterialShapes.Clover4Leaf,
    MaterialShapes.Clover8Leaf,
    MaterialShapes.Puffy,
    MaterialShapes.PuffyDiamond,
    MaterialShapes.Bun,
    MaterialShapes.Pill,
    MaterialShapes.Oval,
    MaterialShapes.Arch,
    MaterialShapes.SemiCircle,
    MaterialShapes.Slanted,
    MaterialShapes.PixelCircle,
)

private val iconCardShape = RoundedCornerShape(16.dp)

@OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterial3ExpressiveApi::class)
@Composable
internal fun IdentityIconSection(
    selectedIcon: String?,
    initials: String,
    onSelect: (String?) -> Unit,
    onImport: () -> Unit,
) {
    var query by remember { mutableStateOf("") }
    val filtered = remember(query) { brandIcons.filter { it.matches(query) } }
    val customSelected = selectedIcon?.startsWith(ICON_CUSTOM_PREFIX) == true
    val defaultLabel = stringResource(R.string.icon_default)
    val customLabel = stringResource(R.string.icon_custom)

    DragonSettingsGroup(R.string.identity_icon) {
        OutlinedTextField(
            value = query,
            onValueChange = { query = it },
            placeholder = { Text(stringResource(R.string.search_icon)) },
            singleLine = true,
            shape = MaterialTheme.shapes.extraLarge,
            trailingIcon = {
                IconButton(
                    onClick = { query = "" },
                    enabled = query.isNotEmpty(),
                ) {
                    Icon(
                        painter = painterResource(R.drawable.close),
                        contentDescription = stringResource(R.string.clear_search),
                    )
                }
            },
            colors = AppObjectsColors.outlinedTextFieldColors(
                backgroundColor = Color.Transparent,
                onBackgroundColor = MaterialTheme.colorScheme.onSurface,
                removeBorder = true,
            ),
            modifier = Modifier
                .fillMaxWidth()
                .dragonSettingGroup(padding = false)
                .padding(horizontal = 10.dp, vertical = 2.dp),
        )

        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            contentPadding = PaddingValues(horizontal = 8.dp, vertical = 8.dp),
            modifier = Modifier
                .fillMaxWidth()
                .dragonSettingGroup(padding = false),
        ) {
            item(key = "default") {
                IconOption(
                    selected = selectedIcon.isNullOrBlank(),
                    label = defaultLabel,
                    accent = MaterialTheme.colorScheme.primary,
                    onClick = { onSelect(null) },
                ) {
                    Text(
                        text = initials,
                        style = MaterialTheme.typography.titleMediumEmphasized,
                    )
                }
            }

            item(key = "custom") {
                IconOption(
                    selected = customSelected,
                    label = customLabel,
                    accent = MaterialTheme.colorScheme.secondary,
                    onClick = onImport,
                ) {
                    if (customSelected) {
                        IdentityIcon(
                            icon = selectedIcon,
                            initials = "+",
                            contentColor = LocalContentColor.current,
                            modifier = Modifier.size(34.dp),
                        )
                    } else {
                        Icon(
                            painter = painterResource(R.drawable.add),
                            contentDescription = customLabel,
                            modifier = Modifier.size(28.dp),
                        )
                    }
                }
            }

            items(filtered, key = { it.id }) { brand ->
                val selected = selectedIcon == brand.value
                IconOption(
                    selected = selected,
                    label = brand.name,
                    accent = brand.color,
                    onClick = { onSelect(brand.value) },
                ) {
                    Icon(
                        painter = painterResource(brand.resId),
                        contentDescription = brand.name,
                        modifier = Modifier.size(30.dp),
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun IconOption(
    selected: Boolean,
    label: String,
    accent: Color,
    onClick: () -> Unit,
    content: @Composable () -> Unit,
) {
    val colorScheme = MaterialTheme.colorScheme
    val selectedPolygon = remember(selected) {
        if (selected) nonSpikyShapes.random() else null
    }
    val shape: Shape = selectedPolygon?.toShape() ?: iconCardShape
    val selectedColor = remember(selected) {
        if (selected) listOf(colorScheme.secondary, colorScheme.tertiary).random() else Color.Transparent
    }
    val background by animateColorAsState(
        if (selected) selectedColor else accent.copy(alpha = 0.16f)
    )
    val contentColor = if (selected) contentColorFor(selectedColor) else accent

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(4.dp),
        modifier = Modifier.width(68.dp),
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(56.dp)
                .clip(shape)
                .background(background)
                .clickable(onClick = onClick),
        ) {
            CompositionLocalProvider(LocalContentColor provides contentColor) {
                content()
            }
        }
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}
