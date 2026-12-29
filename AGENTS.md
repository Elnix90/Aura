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
| `:ui:dragon` | Aura's local copies of Dragon UI components (being replaced by `shared-ui`). Only Aura-specific components stay here. |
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

## Conventions

- Conventional Commits, enforced by pre-commit: `feat|fix|chore|refactor|perf|style|docs|test|ci|build`.
  Examples: `feat: add welcome onboarding flow`, `chore: update Gradle dependencies`.
- Kotlin: 4-space indentation, no wildcard imports, no trailing commas, max line length 150.
  Follow the existing bracket spacing style (`if (cond) {` ... `} else {`).
- Naming: camelCase everywhere; `Context` parameters are called `ctx`; resources use `snake_case`.
- Compose: composables are PascalCase; state hoisted; use `shared-ui` components
  (`io.github.elnix90.shared.*`) instead of duplicating UI in `:ui:dragon` / `:ui:base`.
  Aura-native components (`IdentityCard`, `IdentityTextField`, `LabelText`, Dragon settings sliders,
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

## Dependency notes

- `androidx.compose:compose-bom` + explicit Compose versions coexist in the catalog; keep them aligned.
- `androidx.core:core-ktx` was merged into `androidx.core:core` starting 1.19; do not pull both.
- `shizuku` is intentionally pinned to `13.1.0` (newer versions need a different setup).
- `shared-ui` is published to Maven Central and built against Compose 1.12.x / material3 1.5.x; keep
  Aura's Compose/material3 versions at least that new.
- `androidx.compose.material:material-icons-core` is deprecated; use resources/vector icons where possible.
