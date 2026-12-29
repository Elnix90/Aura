package org.elnix.aura.database.random

import org.elnix.aura.enumsui.onboarding.Country

/**
 * Auto spacing for a national number.
 *
 * Inserts a space between the digit groups described by [Country.numberFormat],
 * so "521234567" with format "2 3 4" becomes "52 123 4567". While typing, digits
 * beyond the template are appended are dropped.
 */
public fun Country.formatNationalNumber(digits: String): String {
    val clean = digits.filter { it.isDigit() }
    val groups = numberFormat.split(' ').mapNotNull { it.toIntOrNull() }
    if (groups.isEmpty()) return clean
    val builder = StringBuilder(clean.length + groups.size)
    var index = 0
    for (size in groups) {
        if (index >= clean.length) break
        if (builder.isNotEmpty()) builder.append(' ')
        val end = minOf(index + size, clean.length)
        builder.append(clean, index, end)
        index = end
    }
    return builder.toString()
}

/**
 * Detects the country whose dialing code is the longest prefix of this phone
 * number, returning the country and the remaining national digits. Returns
 * null when no known dialing code matches.
 */
public fun String.parsePhoneCountry(): Pair<Country, String>? {
    val digits = phoneDigits().removePrefix("+")
    val country = Country.entries
        .sortedByDescending { it.dialingCode.length }
        .firstOrNull { digits.startsWith(it.dialingCode) }
        ?: return null
    return country to digits.removePrefix(country.dialingCode)
}

/**
 * Formats a raw phone value for display: once a dialing code is recognized the
 * number is shown as "+code" followed by the auto spaced national number.
 */
public fun String.formatPhoneValue(): String {
    val digits = phoneDigits()
    if (digits.isEmpty()) return ""
    val country = digits.parsePhoneCountry() ?: return digits
    return "+${country.first.dialingCode} ${country.first.formatNationalNumber(country.second)}"
}

/**
 * Keeps only the digits of a phone value, preserving a leading plus.
 */
public fun String.phoneDigits(): String =
    (if (this.startsWith("+")) "+" else "") + this.filter { it.isDigit() }
