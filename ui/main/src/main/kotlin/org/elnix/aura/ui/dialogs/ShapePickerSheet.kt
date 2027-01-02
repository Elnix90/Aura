package org.elnix.aura.ui.dialogs

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import io.github.elnix90.shared.ui.base.modifiers.conditional
import io.github.elnix90.shared.ui.dragon.components.DragonModalBottomSheet
import org.elnix.aura.database.models.IdentityCardShape
import org.elnix.aura.ktx.alphaMultiplier
import org.elnix.aura.ui.components.identity.card.resolveShape

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ShapePickerSheet(
    selected: IdentityCardShape,
    shapes: List<IdentityCardShape>,
    onDismissRequest: () -> Unit,
    onPicked: (IdentityCardShape) -> Unit,
) {
    DragonModalBottomSheet(
        onDismissRequest = onDismissRequest,
        skipPartiallyExpanded = true,
    ) {
        LazyVerticalGrid(
            columns = GridCells.Fixed(4),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 10.dp, bottom = 50.dp),
            modifier = Modifier.fillMaxWidth(),
        ) {
            items(shapes) { shape ->
                ShapePreview(
                    shape = shape,
                    size = 70.dp,
                    selected = shape == selected,
                ) {
                    onPicked(shape)
                    onDismissRequest()
                }
            }
        }
    }
}

@Composable
fun ShapePreview(
    shape: IdentityCardShape,
    modifier: Modifier = Modifier,
    size: Dp = 30.dp,
    selected: Boolean = false,
    onClick: (() -> Unit)? = null,
) {
    val bgColor by animateColorAsState(
        if (selected) MaterialTheme.colorScheme.secondary else Color.Transparent
    )
    val borderColor by animateColorAsState(
        if (selected) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.primaryContainer
    )
    val resolvedShape = shape.resolveShape()

    Box(
        modifier = modifier
            .aspectRatio(1f, true)
            .size(size)
            .conditional(onClick != null) {
                clip(resolvedShape)
                    .combinedClickable(onClick = { onClick?.invoke() })
            },
        contentAlignment = Alignment.Center,
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(size / 5),
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .clip(resolvedShape)
                    .background(bgColor.alphaMultiplier(0.5f))
                    .border(1.dp, borderColor, resolvedShape)
            )
        }
    }
}
