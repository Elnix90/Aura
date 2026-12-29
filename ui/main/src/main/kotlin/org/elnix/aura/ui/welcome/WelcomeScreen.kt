package org.elnix.aura.ui.welcome

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import io.github.elnix90.runtime.asState
import io.github.elnix90.shared.ui.base.components.Spacer
import io.github.elnix90.shared.ui.dragon.components.DragonButton
import io.github.elnix90.shared.ui.dragon.components.DragonSettingsGroup
import kotlinx.coroutines.launch
import org.elnix.aura.enumsui.onboarding.AgeRange
import org.elnix.aura.enumsui.onboarding.Country
import org.elnix.aura.enumsui.onboarding.Gender
import org.elnix.aura.i18n.R
import org.elnix.aura.settings.stores.map.OnboardingSettingsStore
import org.elnix.aura.settings.stores.map.UiSettingsStore
import org.elnix.aura.ui.dragon.settings.Setting

private const val PAGE_COUNT = 4

/**
 * First launch welcome flow: collects gender, age range and country, one page
 * each, then stores them to feed the random identity generator.
 */
@Composable
fun WelcomeScreen() {
    val ctx = LocalContext.current
    val scope = rememberCoroutineScope()

    val savedGender by OnboardingSettingsStore.gender.asState()
    val savedAgeRange by OnboardingSettingsStore.ageRange.asState()
    val savedCountry by OnboardingSettingsStore.country.asState()

    var page by remember { mutableIntStateOf(0) }
    var gender by remember { mutableStateOf(savedGender) }
    var ageRange by remember { mutableStateOf(savedAgeRange) }
    var country by remember { mutableStateOf(savedCountry) }

    Scaffold(containerColor = MaterialTheme.colorScheme.background) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 24.dp, vertical = 16.dp),
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                repeat(PAGE_COUNT) { index ->
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(6.dp)
                            .clip(CircleShape)
                            .background(
                                if (index <= page) {
                                    MaterialTheme.colorScheme.primary
                                } else {
                                    MaterialTheme.colorScheme.surfaceContainerHighest
                                }
                            )
                    )
                }
            }

            Spacer(20.dp)

            Text(
                text = stringResource(R.string.welcome_step, page + 1, PAGE_COUNT),
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary,
            )
            Spacer(8.dp)

            val titleRes = when (page) {
                0 -> R.string.welcome_gender_title
                1 -> R.string.welcome_age_title
                2 -> R.string.welcome_country_title
                else -> R.string.welcome_radius_title
            }
            val descriptionRes = when (page) {
                0 -> R.string.welcome_gender_description
                1 -> R.string.welcome_age_description
                2 -> R.string.welcome_country_description
                else -> R.string.welcome_radius_description
            }
            Text(
                text = stringResource(titleRes),
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground,
            )
            Spacer(8.dp)
            Text(
                text = stringResource(descriptionRes),
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Spacer(20.dp)

            AnimatedContent(
                targetState = page,
                modifier = Modifier.weight(1f),
                transitionSpec = {
                    fadeIn(tween(220)) togetherWith fadeOut(tween(120))
                },
                label = "welcomePage",
            ) { currentPage ->
                when (currentPage) {
                    0 -> SelectionList(
                        entries = Gender.entries,
                        selected = gender,
                        onSelect = { gender = it },
                        label = { stringResource(it.labelRes) },
                    )

                    1 -> SelectionList(
                        entries = AgeRange.entries,
                        selected = ageRange,
                        onSelect = { ageRange = it },
                        label = { stringResource(it.labelRes) },
                    )

                    2 -> SelectionList(
                        entries = Country.entries,
                        selected = country,
                        onSelect = { country = it },
                        label = { "${it.emoji}  ${it.displayName}  (+${it.dialingCode})" },
                    )

                    else -> DragonSettingsGroup {
                        Setting(UiSettingsStore.radiusKm)
                    }
                }
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 12.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                if (page > 0) {
                    DragonButton(
                        onClick = { page-- },
                        isCancel = true,
                        modifier = Modifier.weight(1f),
                    ) {
                        Text(stringResource(R.string.welcome_back))
                    }
                }
                DragonButton(
                    onClick = {
                        if (page < PAGE_COUNT - 1) {
                            page++
                        } else {
                            scope.launch {
                                OnboardingSettingsStore.gender.set(ctx, gender)
                                OnboardingSettingsStore.ageRange.set(ctx, ageRange)
                                OnboardingSettingsStore.country.set(ctx, country)
                                OnboardingSettingsStore.completed.set(ctx, true)
                            }
                        }
                    },
                    modifier = Modifier.weight(1f),
                ) {
                    Text(stringResource(if (page < PAGE_COUNT - 1) R.string.welcome_next else R.string.welcome_finish))
                }
            }
        }
    }
}

@Composable
private fun <T> SelectionList(
    entries: List<T>,
    selected: T,
    onSelect: (T) -> Unit,
    label: @Composable (T) -> String,
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        items(entries) { entry ->
            val isSelected = entry == selected
            Surface(
                onClick = { onSelect(entry) },
                shape = MaterialTheme.shapes.large,
                color = if (isSelected) {
                    MaterialTheme.colorScheme.primaryContainer
                } else {
                    MaterialTheme.colorScheme.surfaceContainerHigh
                },
                contentColor = if (isSelected) {
                    MaterialTheme.colorScheme.onPrimaryContainer
                } else {
                    MaterialTheme.colorScheme.onSurface
                },
                modifier = Modifier.fillMaxWidth(),
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 20.dp, vertical = 16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = label(entry),
                        style = MaterialTheme.typography.titleMedium,
                        modifier = Modifier.weight(1f),
                    )
                    RadioButton(selected = isSelected, onClick = null)
                }
            }
        }
    }
}
