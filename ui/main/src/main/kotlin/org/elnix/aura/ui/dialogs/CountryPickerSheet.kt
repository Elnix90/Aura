package org.elnix.aura.ui.dialogs

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SegmentedListItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import io.github.elnix90.shared.ui.dragon.components.DragonModalBottomSheet
import org.elnix.aura.enumsui.onboarding.Country
import org.elnix.aura.i18n.R

@OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun CountryPickerSheet(
    selected: Country,
    onDismissRequest: () -> Unit,
    onSelected: (Country) -> Unit,
) {
    val countries = Country.entries
    DragonModalBottomSheet(
        onDismissRequest = onDismissRequest,
        skipPartiallyExpanded = true
    ) {
        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(2.dp),
            contentPadding = PaddingValues(bottom = 60.dp),
            modifier = Modifier.heightIn(max = 600.dp).clip(MaterialTheme.shapes.large),
        ) {
            itemsIndexed(
                items = countries,
                key = { _: Int, it: Country -> it.name },
            ) { index, country ->
                val isSelected = country == selected
                SegmentedListItem(
                    onClick = {
                        onSelected(country)
                        onDismissRequest()
                    },
                    selected = isSelected,
                    content = {
                        Text("${country.emoji}  ${country.displayName}  (+${country.dialingCode})")
                    },
                    trailingContent = {
                        if (isSelected) {
                            Icon(
                                painter = painterResource(R.drawable.check_circle),
                                contentDescription = null,
                            )
                        }
                    },
                    shapes = segmentedListItemShapes(index, countries.size),
                    colors = listItemColors(),
                )
            }
        }
    }
}
