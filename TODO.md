# Aura work TODO

Tracking file for the current batch of tasks. Check items off as they land.

## 0. Project setup (chore PR)
- [x] `mise.toml` with JDK 21 / Android SDK env and tasks (build, test, lint, format, check, build-health)
- [x] ktlint config (`.editorconfig`) + codebase formatted
- [x] CI workflow copied from Dragon-Launcher: ktlint, build, unit tests, Android Lint
- [x] `.pre-commit-config.yaml` (generic hooks, ktlint, gitleaks, conventional commits)
- [x] `.env` for local secrets (git-ignored, not committed)
- [x] `AGENTS.md` and this `TODO.md`

## 1. Migrate to shared-ui components (PR)
- [x] Add `io.github.elnix90.shared:shared-ui` to the version catalog and `:ui:dragon`/`:ui:main` deps
- [x] Replace duplicated `ui/base` helpers/components with `io.github.elnix90.shared.*`
- [x] Replace duplicated `ui/dragon` components (DragonButton, DragonIconButton, DragonSettingsGroup, SwitchRow, ExpandableSection, ValidateCancelButtons, DragonRow, DropDown, dialogs, TextWithDescription, SettingsWithTitle, DialogText, ResetIcon, ActionSelectorRow, Multi/SingleSelect...) with shared-ui and delete dead duplicates
- [x] Replace Aura `AppObjectsColors` with shared `io.github.elnix90.shared.theme.AppObjectsColors`; provide `LocalUseCustomColorChannels` (shared `LocalDisableHapticFeedbackGlobally`/`LocalFullscreen` keep their safe defaults)
- [x] Keep Aura's `SettingFlow` helpers in `:core:base`/`:ui:base` (not UI elements; moving them would drag shared-ui into core modules)
- [x] Keep Aura-native components (IdentityCard, IdentityTextField, LabelText, DragonColumn, ShuffleIcon, settings sliders/wrappers, AuraTheme)
- [x] `mise run build`, `mise run test`, `mise run format-check`, `:ui:dragon:compileDebugAndroidTestKotlin` green (shared-ui declarations are clean; the remaining `build-health` advice is pre-existing project-wide dependency cleanup handled in task 2)

## 2. Update Gradle dependencies (PR)
- [ ] Bump every outdated entry in `gradle/libs.versions.toml` (AGP, Kotlin, KSP, Compose, material3, lifecycle, activity, core, Hilt, Room, etc.)
- [ ] Replace `androidx.core:core-ktx` with `androidx.core:core` (merged at 1.19) and drop duplicate compose entries
- [ ] Update `KOTLIN_METADATA_VERSION` in `build-logic` to match Kotlin
- [ ] Update Gradle wrapper if required by AGP
- [ ] Resolve conflicts and keep build/tests/lint/build-health green

## 3. Welcome screen + geolocation fix (PR)
- [ ] Onboarding route shown on first launch: gender page, age-range page, country page (Material 3 Expressive)
- [ ] Persist onboarding preferences (gender, age range, country) + completed flag via settings-core
- [ ] RandomIdentityProvider / RandomData honour gender (names), age range (birthdate), country (address/phone)
- [ ] Fix NearbyAddressProvider geolocation: request runtime permission, request fresh location when no cached fix, fallback cleanly
- [ ] Fix IdentityEditorScreen street field bound to `editIdentity.name` and shuffle using wrong field
- [ ] Unit tests for generator selection logic
- [ ] `mise run build`, `mise run test`, `mise run lint`, `mise run format-check`
