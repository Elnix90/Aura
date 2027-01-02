package org.elnix.aura.ui.components.identity

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import org.elnix.aura.ui.components.identity.address.formatNearbyDistance
import org.elnix.aura.ui.components.identity.date.formatBirthdate
import org.elnix.aura.ui.components.identity.icon.brandIconFor
import org.elnix.aura.ui.components.identity.icon.brandIcons
import org.elnix.aura.ui.components.identity.icon.iconTonalColors
import org.elnix.aura.ui.components.identity.icon.identityIconInitials
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.util.Locale

class IdentityHelpersTest {
    @Test
    fun birthdateFormatsWithLocaleAndRejectsInvalidInput() {
        val formatted = formatBirthdate("2006-12-01", Locale.FRENCH)!!
        assertTrue(formatted.contains("2006"))
        assertTrue(formatted.contains("décembre", ignoreCase = true))
        assertNull(formatBirthdate("not-a-date", Locale.FRENCH))
    }

    @Test
    fun nearbyDistanceUsesMetersThenKilometers() {
        assertEquals("850 m", formatNearbyDistance(850.0, Locale.US))
        assertEquals("1.5 km", formatNearbyDistance(1500.0, Locale.US))
        assertEquals("1,5 km", formatNearbyDistance(1500.0, Locale.FRENCH))
    }

    @Test
    fun initialsPreferNameAndSurnameThenLabel() {
        assertEquals("AL", identityIconInitials("Ada", "Lovelace", "ignored"))
        assertEquals("AM", identityIconInitials(null, null, "Amazon"))
        assertEquals("?", identityIconInitials(" ", null, null))
    }

    @Test
    fun iconTonalColorsAreDerivedFromSeedAndThemeMode() {
        val seed = Color(0xFFE50914)
        val themePrimary = Color(0xFF6750A4)
        val light = iconTonalColors(seed, themePrimary, isLight = true)
        val dark = iconTonalColors(seed, themePrimary, isLight = false)
        assertTrue(light.container.luminance() > light.content.luminance())
        assertTrue(dark.container.luminance() < dark.content.luminance())
        assertTrue(light.container != dark.container)
    }

    @Test
    fun brandIconsAreUniqueAndSearchable() {
        assertEquals(brandIcons.size, brandIcons.map { it.id }.toSet().size)
        assertEquals("amazon", brandIconFor("brand:amazon")?.id)
        assertNull(brandIconFor("brand:missing"))
        assertEquals(listOf("boulanger"), brandIcons.filter { it.matches("boulanger") }.map { it.id })
        assertTrue(brandIcons.filter { it.matches("bricolage") }.map { it.id }.containsAll(listOf("castorama", "leroymerlin")))
    }
}
