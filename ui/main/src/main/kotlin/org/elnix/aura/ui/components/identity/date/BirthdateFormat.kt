package org.elnix.aura.ui.components.identity.date

import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.format.FormatStyle
import java.util.Locale

internal fun formatBirthdate(value: String, locale: Locale): String? =
    runCatching {
        LocalDate.parse(value).format(DateTimeFormatter.ofLocalizedDate(FormatStyle.LONG).withLocale(locale))
    }.getOrNull()
