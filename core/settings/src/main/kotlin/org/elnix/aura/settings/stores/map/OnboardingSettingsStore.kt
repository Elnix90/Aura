package org.elnix.aura.settings.stores.map

import io.github.elnix90.annotations.SettingKey
import io.github.elnix90.annotations.SettingsStore
import io.github.elnix90.core.settings.boolean
import io.github.elnix90.core.settings.enum
import io.github.elnix90.core.stores.MapSettingsStore
import org.elnix.aura.enumsui.onboarding.AgeRange
import org.elnix.aura.enumsui.onboarding.Country
import org.elnix.aura.enumsui.onboarding.Gender

@SettingsStore
object OnboardingSettingsStore : MapSettingsStore() {
    @SettingKey
    val completed = boolean(default = false)

    @SettingKey
    val gender = enum(Gender.Any)

    @SettingKey
    val ageRange = enum(AgeRange.Any)

    @SettingKey
    val country = enum(Country.France)
}
