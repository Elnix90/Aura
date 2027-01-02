package org.elnix.aura.ui.settings.customization

import androidx.annotation.DrawableRes
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import io.github.elnix90.runtime.asState
import io.github.elnix90.shared.ui.base.components.BoxedIcon
import io.github.elnix90.shared.ui.dragon.components.DragonGroupScope
import io.github.elnix90.shared.ui.dragon.components.DragonSettingsGroup
import io.github.elnix90.shared.ui.dragon.components.ResetIcon
import io.github.elnix90.shared.ui.dragon.text.TextWithDescription
import io.github.elnix90.ui.Setting
import kotlinx.coroutines.launch
import org.elnix.aura.enumsui.onboarding.AgeRange
import org.elnix.aura.enumsui.onboarding.Gender
import org.elnix.aura.i18n.R
import org.elnix.aura.settings.stores.map.OnboardingSettingsStore
import org.elnix.aura.settings.stores.map.UiSettingsStore
import org.elnix.aura.ui.dialogs.CountryPickerSheet
import org.elnix.aura.ui.dialogs.PickerItem
import org.elnix.aura.ui.dialogs.SegmentedPickerSheet

/**
 * Settings section letting the user change the choices picked during onboarding,
 * which drive the random identity generator.
 */
@Composable
fun GeneratorSettingsGroup() {
    val scope = rememberCoroutineScope()

    val gender by OnboardingSettingsStore.gender.asState()
    val ageRange by OnboardingSettingsStore.ageRange.asState()
    val country by OnboardingSettingsStore.country.asState()
    var showGenderSheet by remember { mutableStateOf(false) }
    var showAgeSheet by remember { mutableStateOf(false) }
    var showCountrySheet by remember { mutableStateOf(false) }

    DragonSettingsGroup(
        title = R.string.identity_generator,
        icon = R.drawable.casino,
    ) {
        PickerRow(
            icon = R.drawable.account_circle,
            title = stringResource(R.string.generator_gender),
            description = stringResource(gender.labelRes),
            resetEnabled = gender != OnboardingSettingsStore.gender.default,
            onReset = { scope.launch { OnboardingSettingsStore.gender.reset() } },
            onClick = { showGenderSheet = true },
        )

        PickerRow(
            icon = R.drawable.schedule,
            title = stringResource(R.string.generator_age_range),
            description = stringResource(ageRange.labelRes),
            resetEnabled = ageRange != OnboardingSettingsStore.ageRange.default,
            onReset = { scope.launch { OnboardingSettingsStore.ageRange.reset() } },
            onClick = { showAgeSheet = true },
        )

        PickerRow(
            icon = R.drawable.web,
            title = stringResource(R.string.generator_country),
            description = "${country.emoji}  ${country.displayName}  (+${country.dialingCode})",
            resetEnabled = country != OnboardingSettingsStore.country.default,
            onReset = { scope.launch { OnboardingSettingsStore.country.reset() } },
            onClick = { showCountrySheet = true },
        )

        Setting(UiSettingsStore.autoNearbyAddress)
        Setting(UiSettingsStore.radiusKm)
    }

    if (showGenderSheet) {
        val genderItems = Gender.entries.map {
            PickerItem(value = it, label = stringResource(it.labelRes), selected = it == gender)
        }
        SegmentedPickerSheet(
            sections = listOf(genderItems),
            onDismissRequest = { showGenderSheet = false },
            onSelected = { selected ->
                scope.launch { OnboardingSettingsStore.gender.set(selected) }
            },
        )
    }

    if (showAgeSheet) {
        val ageItems = AgeRange.entries.map {
            PickerItem(value = it, label = stringResource(it.labelRes), selected = it == ageRange)
        }
        SegmentedPickerSheet(
            sections = listOf(ageItems),
            onDismissRequest = { showAgeSheet = false },
            onSelected = { selected ->
                scope.launch { OnboardingSettingsStore.ageRange.set(selected) }
            },
        )
    }

    if (showCountrySheet) {
        CountryPickerSheet(
            selected = country,
            onDismissRequest = { showCountrySheet = false },
            onSelected = { selected ->
                scope.launch { OnboardingSettingsStore.country.set(selected) }
            },
        )
    }
}

@Composable
private fun DragonGroupScope.PickerRow(
    @DrawableRes icon: Int,
    title: String,
    description: String,
    resetEnabled: Boolean,
    onReset: () -> Unit,
    onClick: () -> Unit,
) {
    Row(
        modifier = Modifier
            .dragonSettingGroup()
            .clickable(onClick = onClick),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        BoxedIcon(icon)
        TextWithDescription(
            text = title,
            description = description,
            modifier = Modifier.weight(1f),
        )
        ResetIcon(enabled = resetEnabled, onReset = onReset)
    }
}
