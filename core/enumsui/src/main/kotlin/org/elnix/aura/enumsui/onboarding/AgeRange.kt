package org.elnix.aura.enumsui.onboarding

import androidx.annotation.StringRes
import org.elnix.aura.i18n.R

/**
 * Inclusive age range used to pick generated birthdates.
 */
public enum class AgeRange(
    @StringRes public val labelRes: Int,
    public val minAge: Int,
    public val maxAge: Int,
) {
    Age18to25(R.string.age_range_18_25, 18, 25),
    Age26to35(R.string.age_range_26_35, 26, 35),
    Age36to50(R.string.age_range_36_50, 36, 50),
    Age51to75(R.string.age_range_51_75, 51, 75),
    Any(R.string.age_range_any, 18, 75),
}
