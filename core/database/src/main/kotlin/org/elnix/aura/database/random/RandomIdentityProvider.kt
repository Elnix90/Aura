package org.elnix.aura.database.random

import org.elnix.aura.database.models.AddressData
import org.elnix.aura.database.models.IdentityCardShape
import org.elnix.aura.database.models.IdentityValues
import org.elnix.aura.enumsui.onboarding.AgeRange
import org.elnix.aura.enumsui.onboarding.Country
import org.elnix.aura.enumsui.onboarding.Gender
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import javax.inject.Inject
import javax.inject.Singleton
import kotlin.random.Random

/**
 * Generates realistic looking fake values for a disposable identity.
 *
 * Every value is picked from the bundled lists in [RandomData], so no external
 * service is needed for the plain shuffle buttons. The [randomizeAll] helper
 * builds a complete [IdentityValues] in one call.
 */
@Singleton
public class RandomIdentityProvider
    @Inject
    constructor() {
        public fun randomName(preferences: GeneratorPreferences = GeneratorPreferences()): String {
            val names = countryNames(preferences.country)
            return when (preferences.gender) {
                Gender.Male -> names.maleFirstNames.random()
                Gender.Female -> names.femaleFirstNames.random()
                Gender.Any -> names.firstNames.random()
            }
        }

        public fun randomSurname(preferences: GeneratorPreferences = GeneratorPreferences()): String =
            countryNames(preferences.country).surnames.random()

        public fun randomEmail(preferences: GeneratorPreferences = GeneratorPreferences()): String =
            buildEmail(randomName(preferences), randomSurname(preferences), preferences.country)

        private fun buildEmail(firstName: String, surname: String, country: Country): String {
            val localPart = buildString {
                append(firstName.lowercase())
                if (Random.nextBoolean()) {
                    append('.').append(surname.lowercase())
                }
                if (Random.nextInt(100) < 30) {
                    append(Random.nextInt(10, 999))
                }
            }.sanitizeEmailLocalPart()
            return "$localPart@${emailDomainsFor(country).random()}"
        }

        public fun randomBirthdate(preferences: GeneratorPreferences = GeneratorPreferences()): String {
            val today = LocalDate.now()
            val age = Random.nextInt(preferences.ageRange.minAge, preferences.ageRange.maxAge + 1)
            val birthdate = today.minusYears(age.toLong()).minusDays(Random.nextLong(0, 365))
            return birthdate.format(DateTimeFormatter.ISO_LOCAL_DATE)
        }

        public fun randomPhoneCountry(preferences: GeneratorPreferences = GeneratorPreferences()): Country =
            preferences.country

        public fun randomPhoneNumber(country: Country): String {
            val prefix = country.mobilePrefixes.randomOrNull().orEmpty()
                .take(country.numberLength)
            val suffixLength = (country.numberLength - prefix.length).coerceAtLeast(0)
            val suffix = (1..suffixLength).map { Random.nextInt(10) }.joinToString(separator = "")
            return prefix + suffix
        }

        public fun randomPhone(preferences: GeneratorPreferences = GeneratorPreferences()): String {
            val country = randomPhoneCountry(preferences)
            return "+${country.dialingCode}${randomPhoneNumber(country)}"
        }

        public fun randomStreet(): String = RandomData.streets.random()

        public fun randomCity(): String = RandomData.cities.random()

        public fun randomState(): String = RandomData.states.random()

        public fun randomHouseNumber(): String = Random.nextInt(1, 400).toString()

        public fun randomPostalCode(): String =
            if (Random.nextBoolean()) {
                (1..4).map { Random.nextInt(10) }.joinToString(separator = "")
            } else {
                buildString {
                    append('A' + Random.nextInt(26))
                    append(Random.nextInt(10))
                    append('A' + Random.nextInt(26))
                    append(Random.nextInt(10))
                }
            }

        public fun randomAddress(preferences: GeneratorPreferences = GeneratorPreferences()): AddressData = AddressData(
            street = randomStreet(),
            houseNumber = randomHouseNumber(),
            city = randomCity(),
            postalCode = randomPostalCode(),
            state = randomState(),
            country = preferences.country.displayName,
            additionalInfo = null,
        )

        public fun randomColorHex(): String {
            val argb = 0xFF000000 or Random.nextLong(0x1000000)
            return "#%08X".format(argb)
        }

        public fun IdentityValues?.randomizeAll(preferences: GeneratorPreferences = GeneratorPreferences()): IdentityValues {
            val firstName = randomName(preferences)
            val surname = randomSurname(preferences)
            return (this ?: IdentityValues()).copy(
                color = randomColorHex(),
                colorSecondary = randomColorHex(),
                cardShape = IdentityCardShape.defaultCardShape.name,
                decorShape = IdentityCardShape.decorShapes.random().name,
                email = buildEmail(firstName, surname, preferences.country),
                name = firstName,
                surname = surname,
                birthdate = randomBirthdate(preferences),
                phone = randomPhone(preferences),
                address = randomAddress(preferences),
            )
        }
    }

private fun String.sanitizeEmailLocalPart(): String =
    lowercase().filter { it.isLetterOrDigit() || it == '.' || it == '-' }
