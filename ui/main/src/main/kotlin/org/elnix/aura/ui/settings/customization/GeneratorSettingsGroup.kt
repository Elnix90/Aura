package org.elnix.aura.ui.settings.customization

import androidx.annotation.StringRes
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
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
import io.github.elnix90.shared.ui.base.components.Spacer
import io.github.elnix90.shared.ui.base.model.SelectButtonOption
import io.github.elnix90.shared.ui.dragon.components.DragonGroupScope
import io.github.elnix90.shared.ui.dragon.components.DragonSettingsGroup
import io.github.elnix90.shared.ui.dragon.components.ResetIcon
import io.github.elnix90.shared.ui.dragon.generic.ActionSelectorRow
import io.github.elnix90.shared.ui.dragon.generic.SingleSelectConnectedButtonRow
import io.github.elnix90.shared.ui.dragon.text.TextWithDescription
import kotlinx.coroutines.launch
import org.elnix.aura.enumsui.onboarding.AgeRange
import org.elnix.aura.enumsui.onboarding.Gender
import org.elnix.aura.i18n.R
import org.elnix.aura.settings.stores.map.OnboardingSettingsStore
import org.elnix.aura.ui.dialogs.CountryPickerSheet

private data class GenderOption(
    val value: Gender,
    @StringRes val labelRes: Int,
) : SelectButtonOption {
    override val resId: Int get() = labelRes
    override val iconResId: Int? get() = null
}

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
    var showCountrySheet by remember { mutableStateOf(false) }

    val genderOptions = remember { Gender.entries.map { GenderOption(it, it.labelRes) } }

    DragonSettingsGroup(
        title = R.string.identity_generator,
        icon = R.drawable.casino,
    ) {
        GenderPreference(
            state = gender,
            options = genderOptions,
            onChange = { value -> scope.launch { OnboardingSettingsStore.gender.set(value) } },
            resetEnabled = gender != OnboardingSettingsStore.gender.default,
            onReset = { scope.launch { OnboardingSettingsStore.gender.reset() } },
        )

        ActionSelectorRow(
            options = AgeRange.entries,
            selected = ageRange,
            label = stringResource(R.string.generator_age_range),
            icon = R.drawable.schedule,
            optionLabel = { stringResource(it.labelRes) },
            resetEnabled = ageRange != OnboardingSettingsStore.ageRange.default,
            onReset = { scope.launch { OnboardingSettingsStore.ageRange.reset() } },
        ) { selected ->
            if (selected != null) {
                scope.launch { OnboardingSettingsStore.ageRange.set(selected) }
            }
        }

        Row(
            modifier = Modifier
                .dragonSettingGroup()
                .clickable { showCountrySheet = true },
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            BoxedIcon(R.drawable.web)
            TextWithDescription(
                text = stringResource(R.string.generator_country),
                description = "${country.emoji}  ${country.displayName}  (+${country.dialingCode})",
                modifier = Modifier.weight(1f),
            )
            ResetIcon(
                enabled = country != OnboardingSettingsStore.country.default,
                onReset = { scope.launch { OnboardingSettingsStore.country.reset() } },
            )
        }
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
private fun DragonGroupScope.GenderPreference(
    state: Gender,
    options: List<GenderOption>,
    onChange: (Gender) -> Unit,
    resetEnabled: Boolean,
    onReset: () -> Unit,
) {
    Column(
        modifier = Modifier
            .dragonSettingGroup()
            .padding(vertical = 4.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            BoxedIcon(R.drawable.account_circle)
            Spacer(8.dp)
            Text(
                text = stringResource(R.string.generator_gender),
                style = MaterialTheme.typography.titleMediumEmphasized,
                modifier = Modifier.weight(1f),
            )
            ResetIcon(enabled = resetEnabled, onReset = onReset)
        }

        SingleSelectConnectedButtonRow(
            entries = options,
            modifier = Modifier.fillMaxWidth(),
            checked = { it.value == state },
            onCheck = { onChange(it.value) },
        )
    }
}
