package org.elnix.aura.database.remote

import org.elnix.aura.database.models.AddressData
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class NearbyAddressProviderTest {
    @Test
    fun `osm tags keep the building address and reverse fallback fills gaps`() {
        val tags = mapOf(
            "addr:housenumber" to "12",
            "addr:street" to "Rue de Rivoli"
        )
        val fallback = AddressData(
            street = "Wrong street",
            houseNumber = "1",
            city = "Paris",
            postalCode = "75001",
            state = "Île-de-France",
            country = "France",
            additionalInfo = "1er arrondissement"
        )

        val address = buildOsmAddress(tags, fallback)!!

        assertEquals("12", address.houseNumber)
        assertEquals("Rue de Rivoli", address.street)
        assertEquals("Paris", address.city)
        assertEquals("75001", address.postalCode)
        assertEquals("Île-de-France", address.state)
        assertEquals("France", address.country)
        assertEquals("1er arrondissement", address.additionalInfo)
    }

    @Test
    fun `an element without house number is rejected`() {
        assertNull(buildOsmAddress(mapOf("addr:street" to "Rue de Rivoli"), null))
        assertNull(buildOsmAddress(mapOf("addr:housenumber" to "  "), null))
    }

    @Test
    fun `element point works for nodes and ways`() {
        assertEquals(48.0, OverpassElement(lat = 48.0, lon = 2.0).point()?.lat)
        assertEquals(2.0, OverpassElement(center = OverpassCenter(48.0, 2.0)).point()?.lon)
        assertNull(OverpassElement().point())
        assertNull(OverpassElement(lat = 0.0, lon = 0.0).point())
    }
}
