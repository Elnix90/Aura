package org.elnix.aura.enumsui.onboarding

import androidx.annotation.StringRes
import org.elnix.aura.i18n.R

/**
 * Gender used to pick generated first names.
 */
public enum class Gender(
    @StringRes public val labelRes: Int,
) {
    Male(R.string.gender_male),
    Female(R.string.gender_female),
    Any(R.string.gender_any),
}
