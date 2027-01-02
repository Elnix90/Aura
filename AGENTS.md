# AGENTS.md — Aura

Context and rules for anyone (human or AI) working in this repository.

## Project

Aura ("Lie a little") is an offline-first Android app that generates and manages fake identities
(names, birthdates, addresses, emails, phones, notes) for privacy. Kotlin + Jetpack Compose,
Material 3 Expressive styling, single-activity, edge-to-edge.

- Repository: https://github.com/Elnix90/Aura (default branch `main`)
- License: GPL-3.0
- UI components shared across Elnix's apps live in
  https://github.com/Elnix90/Shared-library and are consumed from Maven Central as
  `io.github.elnix90.shared:shared-ui`.
- Local clones used while developing: `~/Aura`, `~/Shared-library`, `~/Dragon-Launcher`.

## Module layout

| Module | Purpose |
|---|---|
| `:app` | Application entry point, `MainActivity`, Hilt setup, signing config. |
| `:core:base` | Shared base models, navigation routes (`core/base/.../navigaton/Navigation.kt`), utils, `SettingFlow`. |
| `:core:ktx` | Kotlin extension utilities (the only module with unit tests so far). |
| `:core:i18n` | Translations / string resources. |
| `:core:models` | ViewModels (`IdentitiesViewModel`, `SecurityViewModel`, `DragonLogViewModel`). |
| `:core:enumsui` | UI enums (themes, button options, lock methods...). |
| `:core:security` | PIN/pattern/biometric security. |
| `:core:settings` | Settings stores built on `io.github.elnix90.settings` (DataStore-backed). |
| `:core:database` | Room database, repositories, random identity generator (`RandomIdentityProvider`, `RandomData`), nearby address lookup (`NearbyAddressProvider`). |
| `:ui:base` | Aura-only UI infrastructure: navigator, composition locals, settings placement, animations. |
| `:ui:theme` | `AuraTheme`, color schemes, typography. |
| `:ui:main` | All screens, dialogs, settings tabs, onboarding. |

## Build & tooling

Everything goes through `mise` (see `mise.toml`; `JAVA_HOME` = JDK 21, `ANDROID_HOME` = local Android SDK,
`compileSdk = 37`, `minSdk = 26`).

```bash
mise run build          # ./gradlew assembleDebug
mise run test           # ./gradlew testDebugUnitTest
mise run lint           # ./gradlew lint
mise run format         # ktlint --format
mise run format-check   # ktlint
mise run check          # ktlint + unit tests
mise run build-health   # dependency analysis (fails on any issue)
mise run setup-hooks    # installs pre-commit + commit-msg hooks
mise exec -- ./gradlew <task>   # any other Gradle task
```

- `.env` is git-ignored and holds local secrets (release signing values, GitHub tokens). Never commit it,
  never echo its contents, and never hardcode tokens in tracked files.
- CI: `.github/workflows/android-ci.yml` runs ktlint, `assembleDebug`, `testDebugUnitTest` and `lint`
  on every push and PR.
- `.editorconfig` is the single source of truth for ktlint / IDE formatting; `ktlint` 1.8.0 is pinned in
  `mise.toml`. `ktlint` must report zero errors before committing.

### Release process

1. Bump `versionName` and increment `versionCode` by 1 in `app/build.gradle.kts` (e.g. 1.1.2 / 4 ->
   1.1.3 / 5).
2. Add the next numeric changelog file in `fastlane/metadata/android/en-US/changelogs/<versionCode>.txt`
   using `changelog_template.txt`: version line, date line, `[NEW]` / `[IMPROVED]` / `[FIXED]` /
   `[ISSUES]` section markers, then `* ` bullets. Installers pick the highest numbered file.
3. Mirror the same file to `app/src/main/assets/changelogs/<versionCode>.txt`. The
   `copyChangelogsToAssets` Gradle task (wired to `preBuild` in `app/build.gradle.kts`) copies the
   fastlane folder into assets so the in-app changelog works; keep the generated asset tracked in git so
   the working tree stays clean after builds.
4. Open a PR titled `chore(release): X.Y.Z`, wait for all CI checks to pass, merge to `main`, then
   push tag `vX.Y.Z`. `.github/workflows/release.yml` triggers on `v*` tags, reads
   `.github/scripts/read-changelog.sh` (latest numeric fastlane file) for the release body and creates
   the GitHub Release. Previous releases have both `vX.Y.Z` and `X.Y.Z` tags on the release commit
   because the release action uses the plain version name.
5. Release workflow quirks: output files are still named `DragonLauncher-<version>.apk` and the release
   body still warns about "Dragon" / Play Protect (legacy naming from a sister app). Leave those alone
   unless asked. Signing is read from `.env` locally; in CI it comes from `KEYSTORE_FILE_B64`,
   `KEYSTORE_PASSWORD`, `KEY_ALIAS` and `KEY_PASSWORD` secrets. Never commit `.env`.

### Validation before commit / PR

- Run `mise exec -- ktlint` (must be zero errors) and
  `mise exec -- ./gradlew :app:assembleDebug testDebugUnitTest lint --console=plain -q`.
- Locally the build prints `No signing config found, APK will be unsigned`; that is expected without
  `.env` signing values.
- Useful tests: `core/database/src/test/.../random/RandomIdentityProviderTest.kt` covers names, emails,
  phones, addresses and country preferences; `ui/main/src/test/.../IdentityHelpersTest.kt` covers
  initials, birthdate/phone formatting and nearby distance formatting.
- GitHub PR checks can be watched with `gh pr checks <number> --watch --interval 10`; PRs are merged
  on GitHub (`gh pr merge`), then tag the merged commit on `main`.

## Conventions

- Conventional Commits, enforced by pre-commit: `feat|fix|chore|refactor|perf|style|docs|test|ci|build`.
  Examples: `feat: add welcome onboarding flow`, `chore: update Gradle dependencies`.
- Kotlin: 4-space indentation, no wildcard imports, no trailing commas, max line length 150.
  Follow the existing bracket spacing style (`if (cond) {` ... `} else {`).
- Naming: camelCase everywhere; `Context` parameters are called `ctx`; resources use `snake_case`.
- Compose: composables are PascalCase; state hoisted; use `shared-ui` components
  (`io.github.elnix90.shared.*`) and the settings-plugin UI (`io.github.elnix90.ui.*`) instead of
  duplicating UI in `:ui:base`. Aura-native components (`IdentityCard`, `IdentityTextField`,
  `AuraTheme`) stay in Aura.
- Dependencies are declared in `gradle/libs.versions.toml` and referenced as `libs.*`; never hardcode
  versions in module build files.
- `build-logic/` holds the convention plugins (`aura.library`, `aura.compose`, `aura.application`,
  `aura.hilt`, `aura.serialization`). `KOTLIN_METADATA_VERSION` in
  `build-logic/src/main/kotlin/aura/buildlogic/ConventionUtils.kt` must match the Kotlin version.
- Settings: new user preferences are declared as `Setting` objects in `core/settings/.../stores/map/` and
  exposed through `AllStores`; read them in Compose with `.asState()`.
- Navigation: Navigation 3, routes in `NavigationRoute` (`core/base/.../navigaton/Navigation.kt`),
  wired in `ui/main/.../MainAppUi.kt`.
- Strings: user-facing text lives in `:core:i18n` resources (`snake_case` keys), not hardcoded in screens.
- Tests: unit tests under `<module>/src/test/kotlin` (JUnit4). Instrumented Compose tests under
  `<module>/src/androidTest/kotlin`. Add a test for new generator/branch logic.
- Design: Material 3 Expressive — bold shapes, tonal surfaces, bouncy specs from `shared-ui`. Keep
  accessibility (content descriptions, touch targets, scalable text) intact.

## Domain notes and gotchas

### Internationalization

- Every user-visible string must have both an English entry in
  `core/i18n/src/main/res/values/strings.xml` and a French entry in
  `core/i18n/src/main/res/values-fr/strings.xml`. Keep keys identical and remove resources when their
  feature/setting is removed.
- Prefer vector drawables in `core/i18n/src/main/res/drawable` over deprecated Material icon
  dependencies. New icons used in this batch: `location_on.xml`.
- Format string arguments with positional placeholders (`%1$s`) and pass them from
  `ctx.getString(R.string.x, arg)`.

### Onboarding and settings persistence

- `OnboardingSettingsStore.completed` defaults to `false`; `MainAppUi` shows `WelcomeScreen` only while
  it is false.
- Do not launch onboarding completion writes from a `rememberCoroutineScope` inside `WelcomeScreen`:
  when `completed` flips, the welcome branch leaves composition and cancels that scope before all writes
  finish, causing onboarding to reappear after updates. `WelcomeScreen` now takes an
  `onFinish(Gender, AgeRange, Country)` callback and `MainAppUi` launches the writes in its own retained
  `rememberCoroutineScope`.
- Settings stores live in `core/settings/.../stores/map`, are registered through `AllStores` (Hilt/KSP
  annotation processing in `:app`), and are read with `.asState()`. New settings need wiring through their
  store, any composition-local, UI usage, and both EN/FR strings; deleting a setting means grepping for
  all of those (the removed linear card colour interpolation touched `UiSettingsStore`,
  `ProvideCompositionLocals`, `LocalCardColorLerpAmount`, `IdentityCard`, `AppearanceTab` and legacy
  strings).

### Identity editor and card

- `IdentityEditorScreen` auto-saves edits (debounced `persistIdentity` + save on focus loss/back), shows
  a live `IdentityCard` preview at the top built with `IdentityValues.toPreviewIdentity(id)` and uses
  `create_identity` ("Create identity") for new identities vs `edit_identity` ("Edit identity").
- `IdentityCard` keeps decorative background shapes animated, but the identity icon must not zoom or
  rotate. Card phone values are rendered through the shared `formatPhoneValue()` helper.
- Editor appearance rows: `AppearanceColorRow` shows the colour preview first (40dp) and has no boxed
  `colorize_filled` icon; `AppearanceShapeRow` shows `ShapePreview(size = 48.dp)` first and has no boxed
  `shapes` icon. `ShapePreview` uses `aspectRatio(1f, true)` so shapes never stretch, including in the
  `ShapePickerSheet` grid (keep its spacing/content padding as-is).
- Icon picker (`IdentityIconSection` / `IdentityIcon`): built-in `BrandIcon` entries carry a brand
  seed `Color` (monochrome vector drawables have no colour of their own); custom images get a seed from
  `androidx.palette` (`Palette.from(bitmap)`), and default/custom fall back to `colorScheme.primary` /
  `secondary`. `iconTonalColors()` harmonizes the seed with the theme primary and uses Material Color
  Utilities (`MaterialColors.getColorRoles(seed, isLight)`) to compute `container` and `content`
  colors (like wallpaper dynamic theming); the same helper drives the identity card icon background
  via `rememberIdentityIconColors()`. Selection only morphs the 56dp rounded-square
  `MaterialShapes.Cookie4Sided` into a random non-spiky Material shape using `Morph` +
  `animateFloatAsState`; it does not change the option colors. Search field trailing `IconButton`
  clears the query and is only enabled when non-empty; it uses the `close` drawable and `clear_search`
  content description.

### Random data and nearby addresses

- `RandomIdentityProvider` is seeded from `GeneratorPreferences` (country, gender, age range). Country
  name lists live in `core/database/.../random/CountryNames.kt`; `frenchNames` intentionally has 200
  male first names, 200 female first names and 100 surnames, and tests require every `Country` to have at
  least 5 entries in each list. Keep `countryNames(country)` exhaustive and covered by
  `RandomIdentityProviderTest`.
- Email suggestions are defined in `core/database/.../random/EmailDomains.kt`:
  `globalEmailDomains` is `gmail.com`, `outlook.com`, `proton.me`, and `emailDomainsFor(country)` appends
  3 country-specific providers so each country gets 6 unique domains. Any new `Country` enum entry must
  be added to the exhaustive `when` in `emailDomainsFor`. `RandomIdentityProvider.randomEmail` uses the
  preference country. Do not reintroduce the old generic 26-domain list in `RandomData`.
- `NearbyAddressProvider` returns `distanceMeters` in its `Success` result. `IdentityEditorScreen` shows
  success as a toast formatted by `formatNearbyDistance()` (`m` under 1 km, localized `km` above) and
  shows permission/location/no-address errors inline in `RandomAddressSection`.
- `RandomAddressSection` lives inside the existing `DragonSettingsGroup(R.string.identity_address)`
  `DragonGroupScope`; do not stack another `.dragonSettingGroup()` wrapper or replace the group's
  row/column scopes. Its button uses the `location_on` icon and swaps it for a `LoadingIndicator` via
  `AnimatedContent` while loading. Status/permission/loading blocks should each be a single child inside
  their own `AnimatedVisibility` so layout does not jump or stack siblings.

## Dependency notes

- `androidx.compose:compose-bom` + explicit Compose versions coexist in the catalog; keep them aligned.
- `androidx.core:core-ktx` was merged into `androidx.core:core` starting 1.19; do not pull both.
- `shizuku` is intentionally pinned to `13.1.0` (newer versions need a different setup).
- `shared-ui` is published to Maven Central and built against Compose 1.12.x / material3 1.5.x; keep
  Aura's Compose/material3 versions at least that new.
- `androidx.compose.material:material-icons-core` is deprecated; use resources/vector icons where possible.
