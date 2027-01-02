package org.elnix.aura.database.random

import org.elnix.aura.database.models.IdentityCardShape
import org.elnix.aura.database.models.IdentityValues
import org.elnix.aura.enumsui.onboarding.AgeRange
import org.elnix.aura.enumsui.onboarding.Country
import org.elnix.aura.enumsui.onboarding.Gender
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.time.LocalDate
import java.time.Period

class RandomIdentityProviderTest {
    private val provider = RandomIdentityProvider()

    @Test
    fun `gender preference restricts generated first names`() {
        val male = GeneratorPreferences(gender = Gender.Male, country = Country.France)
        val female = GeneratorPreferences(gender = Gender.Female, country = Country.France)
        val names = countryNames(Country.France)
        repeat(50) {
            assertTrue(provider.randomName(male) in names.maleFirstNames)
            assertTrue(provider.randomName(female) in names.femaleFirstNames)
            assertTrue(provider.randomName() in names.firstNames)
        }
    }

    @Test
    fun `country preference drives generated names`() {
        val japanese = GeneratorPreferences(country = Country.Japan)
        val names = countryNames(Country.Japan)
        repeat(20) {
            assertTrue(provider.randomName(japanese) in names.firstNames)
            assertTrue(provider.randomSurname(japanese) in names.surnames)
        }
    }

    @Test
    fun `every country provides non-empty name lists`() {
        Country.entries.forEach { country ->
            val names = countryNames(country)
            assertTrue(country.name, names.maleFirstNames.isNotEmpty())
            assertTrue(country.name, names.femaleFirstNames.isNotEmpty())
            assertTrue(country.name, names.surnames.isNotEmpty())
        }
    }

    @Test
    fun `french names are rich enough and every country has several names`() {
        val french = countryNames(Country.France)
        assertTrue(french.maleFirstNames.size >= 200)
        assertTrue(french.femaleFirstNames.size >= 200)
        assertTrue(french.surnames.size >= 100)
        Country.entries.forEach { country ->
            val names = countryNames(country)
            assertTrue(country.name, names.maleFirstNames.size >= 5)
            assertTrue(country.name, names.femaleFirstNames.size >= 5)
            assertTrue(country.name, names.surnames.size >= 5)
        }
    }

    @Test
    fun `email domains are common providers plus country specific ones`() {
        Country.entries.forEach { country ->
            val domains = emailDomainsFor(country)
            assertTrue(country.name, domains.containsAll(listOf("gmail.com", "outlook.com", "proton.me")))
            assertTrue(country.name, domains.size in 5..6)
            assertEquals(country.name, domains.size, domains.toSet().size)
        }
        assertTrue("orange.fr" in emailDomainsFor(Country.France))
        repeat(50) {
            val email = provider.randomEmail(GeneratorPreferences(country = Country.France))
            assertTrue(email.substringAfter('@') in emailDomainsFor(Country.France))
        }
    }

    @Test
    fun `card shape defaults and decor shape fallback are stable`() {
        assertEquals(IdentityCardShape.RoundedSquare, IdentityCardShape.cardShape(null))
        assertEquals(IdentityCardShape.Heart, IdentityCardShape.cardShape("Heart"))
        val fallback = IdentityCardShape.decorShape(null, 42L)
        assertEquals(fallback, IdentityCardShape.decorShape(null, 42L))
        assertTrue(fallback != IdentityCardShape.RoundedSquare && fallback != IdentityCardShape.Circle)
    }

    @Test
    fun `age range preference keeps generated birthdates inside the range`() {
        val today = LocalDate.now()
        for (range in AgeRange.entries) {
            repeat(50) {
                val birthdate = LocalDate.parse(provider.randomBirthdate(GeneratorPreferences(ageRange = range)))
                val age = Period.between(birthdate, today).years
                assertTrue("age $age not in ${range.minAge}..${range.maxAge}", age in range.minAge..range.maxAge)
            }
        }
    }

    @Test
    fun `country preference drives phone and address country`() {
        val preferences = GeneratorPreferences(country = Country.Israel)
        assertEquals(Country.Israel, provider.randomPhoneCountry(preferences))
        repeat(20) {
            val phone = provider.randomPhone(preferences)
            assertTrue(phone.startsWith("+972"))
            assertEquals(4 + Country.Israel.numberLength, phone.length)
            assertEquals("Israel", provider.randomAddress(preferences).country)
            assertTrue(provider.randomState() in RandomData.states)
        }
    }

    @Test
    fun `randomizeAll uses matching name surname email and preferences`() {
        val preferences = GeneratorPreferences(
            gender = Gender.Female,
            ageRange = AgeRange.Age26to35,
            country = Country.France,
        )
        repeat(20) {
            val values = with(provider) { (null as IdentityValues?).randomizeAll(preferences) }
            val names = countryNames(Country.France)
            assertTrue(values.name in names.femaleFirstNames)
            assertTrue(values.surname in names.surnames)
            assertTrue(values.email!!.startsWith(values.name!!.lowercase()))
            assertEquals(Country.France.displayName, values.address?.country)
            assertTrue(values.phone!!.startsWith("+33"))
            assertTrue(values.color!!.startsWith("#"))
            assertTrue(values.colorSecondary!!.startsWith("#"))
            assertTrue(values.decorShape in IdentityCardShape.decorShapes.map { it.name })
        }
    }

    @Test
    fun `french mobile numbers use 06 or 07 without 04`() {
        val preferences = GeneratorPreferences(country = Country.France)
        repeat(100) {
            val phone = provider.randomPhone(preferences)
            assertTrue(phone.startsWith("+33"))
            val national = phone.removePrefix("+33")
            assertEquals(Country.France.numberLength, national.length)
            assertTrue(national.first() in setOf('6', '7'))
            assertTrue(!national.startsWith("4"))
        }
    }

    @Test
    fun `every country generates a mobile prefix matching its length`() {
        Country.entries.forEach { country ->
            assertTrue(country.name, country.mobilePrefixes.isNotEmpty())
            assertTrue(country.name, country.mobilePrefixes.all { it.length in 1..country.numberLength })
            repeat(30) {
                val national = provider.randomPhoneNumber(country)
                assertEquals(country.name, country.numberLength, national.length)
                assertTrue(country.name, national.all { it.isDigit() })
                assertTrue(country.name, country.mobilePrefixes.any { national.startsWith(it) })
            }
        }
    }

    @Test
    fun `parsePhoneCountry matches the longest dialing code prefix`() {
        val fr = "+33612345678".parsePhoneCountry()
        assertEquals(Country.France, fr?.first)
        assertEquals("612345678", fr?.second)

        val us = "+14155552671".parsePhoneCountry()
        assertEquals(Country.UnitedStates, us?.first)
        assertEquals("4155552671", us?.second)

        val il = "+972521234567".parsePhoneCountry()
        assertEquals(Country.Israel, il?.first)
        assertEquals("521234567", il?.second)

        assertNull("999123".parsePhoneCountry())
    }

    @Test
    fun `formatPhoneValue groups digits using the detected country format`() {
        assertEquals("+33 6 12 34 56 78", "+33612345678".formatPhoneValue())
        assertEquals("+1 415 555 2671", "+14155552671".formatPhoneValue())
        assertEquals("", "".formatPhoneValue())
    }
}
