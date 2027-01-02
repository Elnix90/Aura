package org.elnix.aura.ui.dialogs

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme.shapes
import androidx.compose.material3.SegmentedListItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import io.github.elnix90.shared.ui.base.components.Spacer
import io.github.elnix90.shared.ui.dragon.components.DragonModalBottomSheet
import org.elnix.aura.i18n.R

internal data class PickerItem<T>(
    val value: T,
    val label: String,
    val selected: Boolean = false,
    val key: String = label,
)

@OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterial3ExpressiveApi::class)
@Composable
internal fun <T> SegmentedPickerSheet(
    sections: List<List<PickerItem<T>>>,
    onDismissRequest: () -> Unit,
    onSelected: (T) -> Unit,
) {
    val visibleSections = sections.filter { it.isNotEmpty() }
    DragonModalBottomSheet(
        onDismissRequest = onDismissRequest,
        skipPartiallyExpanded = true,
    ) {
        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(2.dp),
            contentPadding = PaddingValues(bottom = 60.dp),
            modifier = Modifier.heightIn(max = 600.dp).clip(shapes.large),
        ) {
            visibleSections.forEachIndexed { sectionIndex, section ->
                if (sectionIndex > 0) {
                    item(key = "spacer_$sectionIndex") { Spacer(12.dp) }
                }
                itemsIndexed(
                    items = section,
                    key = { index, item -> "${sectionIndex}_${item.key}_$index" },
                ) { index, item ->
                    SegmentedListItem(
                        onClick = {
                            onSelected(item.value)
                            onDismissRequest()
                        },
                        selected = item.selected,
                        content = { Text(item.label) },
                        trailingContent = {
                            if (item.selected) {
                                Icon(
                                    painter = painterResource(R.drawable.check_circle),
                                    contentDescription = null,
                                )
                            }
                        },
                        shapes = segmentedListItemShapes(index, section.size),
                        colors = listItemColors(),
                    )
                }
            }
        }
    }
}
