package org.elnix.aura.enumsui.onboarding

/**
 * Country fed to the random generator: it drives the address country and the
 * phone number dialing code, length and digit grouping.
 */
public enum class Country(
    public val iso: String,
    public val displayName: String,
    public val dialingCode: String,
    public val numberLength: Int,
    public val numberFormat: String,
    public val emoji: String,
    public val mobilePrefixes: List<String>,
) {
    France("FR", "France", "33", 9, "1 2 2 2 2", "\uD83C\uDDEB\uD83C\uDDF7", listOf("6", "7")),
    UnitedStates("US", "United States", "1", 10, "3 3 4", "\uD83C\uDDFA\uD83C\uDDF8", listOf("2", "3", "4", "5", "6", "7", "8", "9")),
    Canada("CA", "Canada", "1", 10, "3 3 4", "\uD83C\uDDE8\uD83C\uDDE6", listOf("2", "3", "4", "5", "6", "7", "8", "9")),
    UnitedKingdom("GB", "United Kingdom", "44", 10, "4 3 3", "\uD83C\uDDEC\uD83C\uDDE7", listOf("7")),
    Ireland("IE", "Ireland", "353", 9, "2 3 4", "\uD83C\uDDEE\uD83C\uDDEA", listOf("8")),
    Germany("DE", "Germany", "49", 11, "2 3 3 3", "\uD83C\uDDE9\uD83C\uDDEA", listOf("15", "16", "17")),
    Spain("ES", "Spain", "34", 9, "3 3 3", "\uD83C\uDDEA\uD83C\uDDF8", listOf("6", "7")),
    Italy("IT", "Italy", "39", 10, "3 3 4", "\uD83C\uDDEE\uD83C\uDDF9", listOf("3")),
    Portugal("PT", "Portugal", "351", 9, "3 3 3", "\uD83C\uDDF5\uD83C\uDDF9", listOf("9")),
    Netherlands("NL", "Netherlands", "31", 9, "3 3 3", "\uD83C\uDDF3\uD83C\uDDF1", listOf("6")),
    Belgium("BE", "Belgium", "32", 9, "3 3 3", "\uD83C\uDDE7\uD83C\uDDEA", listOf("4")),
    Switzerland("CH", "Switzerland", "41", 9, "2 3 4", "\uD83C\uDDE8\uD83C\uDDED", listOf("7")),
    Austria("AT", "Austria", "43", 10, "3 3 4", "\uD83C\uDDE6\uD83C\uDDF9", listOf("6")),
    Sweden("SE", "Sweden", "46", 9, "3 3 3", "\uD83C\uDDF8\uD83C\uDDEA", listOf("7")),
    Norway("NO", "Norway", "47", 8, "2 3 3", "\uD83C\uDDF3\uD83C\uDDF4", listOf("4", "9")),
    Denmark("DK", "Denmark", "45", 8, "2 2 2 2", "\uD83C\uDDE9\uD83C\uDDF0", listOf("2", "3", "4", "5", "6", "7", "8", "9")),
    Finland("FI", "Finland", "358", 9, "2 3 4", "\uD83C\uDDEB\uD83C\uDDEE", listOf("4", "5")),
    Poland("PL", "Poland", "48", 9, "3 3 3", "\uD83C\uDDF5\uD83C\uDDF1", listOf("5", "6", "7", "8")),
    CzechRepublic("CZ", "Czech Republic", "420", 9, "3 3 3", "\uD83C\uDDE8\uD83C\uDDFF", listOf("6", "7")),
    Greece("GR", "Greece", "30", 10, "3 3 4", "\uD83C\uDDEC\uD83C\uDDF7", listOf("69")),
    Turkey("TR", "Turkey", "90", 10, "3 3 4", "\uD83C\uDDF9\uD83C\uDDF7", listOf("5")),
    Ukraine(
        "UA", "Ukraine", "380", 9, "2 3 4", "\uD83C\uDDFA\uD83C\uDDE6",
        listOf("39", "50", "63", "66", "67", "68", "73", "75", "77", "91", "92", "93", "94", "95", "96", "97", "98", "99")
    ),
    Israel("IL", "Israel", "972", 9, "2 3 4", "\uD83C\uDDEE\uD83C\uDDF1", listOf("5")),
    India("IN", "India", "91", 10, "3 3 4", "\uD83C\uDDEE\uD83C\uDDF3", listOf("6", "7", "8", "9")),
    Australia("AU", "Australia", "61", 9, "2 3 4", "\uD83C\uDDE6\uD83C\uDDFA", listOf("4")),
    NewZealand("NZ", "New Zealand", "64", 9, "2 3 4", "\uD83C\uDDF3\uD83C\uDDFF", listOf("2")),
    Japan("JP", "Japan", "81", 10, "3 3 4", "\uD83C\uDDEF\uD83C\uDDF5", listOf("70", "80", "90")),
    SouthKorea("KR", "South Korea", "82", 10, "2 4 4", "\uD83C\uDDF0\uD83C\uDDF7", listOf("10")),
    China("CN", "China", "86", 11, "3 4 4", "\uD83C\uDDE8\uD83C\uDDF3", listOf("13", "15", "18", "19")),
    Brazil(
        "BR", "Brazil", "55", 11, "2 5 4", "\uD83C\uDDE7\uD83C\uDDF7",
        listOf("119", "219", "319", "419", "519", "619", "719", "819", "859", "919")
    ),
    Mexico("MX", "Mexico", "52", 10, "3 3 4", "\uD83C\uDDF2\uD83C\uDDFD", listOf("55", "81", "33", "44", "22", "56", "77", "99")),
    Argentina("AR", "Argentina", "54", 10, "3 3 4", "\uD83C\uDDE6\uD83C\uDDF7", listOf("9")),
    SouthAfrica("ZA", "South Africa", "27", 9, "3 3 3", "\uD83C\uDDFF\uD83C\uDDE6", listOf("6", "7", "8")),
    Egypt("EG", "Egypt", "20", 10, "3 3 4", "\uD83C\uDDEA\uD83C\uDDEC", listOf("1")),
    Nigeria("NG", "Nigeria", "234", 10, "3 3 4", "\uD83C\uDDF3\uD83C\uDDEC", listOf("7", "8", "9")),
    SaudiArabia("SA", "Saudi Arabia", "966", 9, "2 3 4", "\uD83C\uDDF8\uD83C\uDDE6", listOf("5")),
    UnitedArabEmirates("AE", "United Arab Emirates", "971", 9, "2 3 4", "\uD83C\uDDE6\uD83C\uDDEA", listOf("5")),
    Singapore("SG", "Singapore", "65", 8, "4 4", "\uD83C\uDDF8\uD83C\uDDEC", listOf("8", "9")),
}
