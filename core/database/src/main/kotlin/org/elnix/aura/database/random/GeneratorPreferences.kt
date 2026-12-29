package org.elnix.aura.database.random

import org.elnix.aura.enumsui.onboarding.AgeRange
import org.elnix.aura.enumsui.onboarding.Country
import org.elnix.aura.enumsui.onboarding.Gender

/**
 * Preferences collected during the welcome screen and fed to the random
 * generator.
 */
public data class GeneratorPreferences(
    public val gender: Gender = Gender.Any,
    public val ageRange: AgeRange = AgeRange.Any,
    public val country: Country = Country.France,
)
