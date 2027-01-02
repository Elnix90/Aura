package org.elnix.aura.ui.dialogs

import androidx.compose.runtime.Composable
import org.elnix.aura.enumsui.onboarding.Country

@Composable
fun CountryPickerSheet(
    selected: Country,
    onDismissRequest: () -> Unit,
    onSelected: (Country) -> Unit,
) {
    fun label(country: Country) = "${country.emoji}  ${country.displayName}  (+${country.dialingCode})"
    val selectedItem = PickerItem(
        value = selected,
        label = label(selected),
        selected = true,
        key = selected.name,
    )
    val otherItems = Country.entries
        .filter { it != selected }
        .map { country ->
            PickerItem(
                value = country,
                label = label(country),
                key = country.name,
            )
        }
    SegmentedPickerSheet(
        sections = listOf(listOf(selectedItem), otherItems),
        onDismissRequest = onDismissRequest,
        onSelected = onSelected,
    )
}
