# Repository Guidelines

## Project Structure & Module Organization
GymTracker is a modular Kotlin Android app using Jetpack Compose, Navigation 3, Koin, and Room.
- `app/`: application entry points, dependency wiring, and navigation.
- `feature/home/`, `feature/newexercise/`, `feature/newworkout/`: screens, ViewModels, state, actions, events, and navigation routes.
- `core/model/`: shared models; `core/data/`: repositories and data sources; `core/database/`: Room entities, DAOs, converters, and exported schemas.
- `core/designsystem/` and `core/ui/`: themes and reusable Compose components.
- `assets/src/main/res/`: shared drawables and strings.
- `build-logic/convention/`: shared Gradle plugins; `gradle/libs.versions.toml`: dependency versions.

Module sources live in `src/main/java/`, local tests in `src/test/java/`, and device tests in `src/androidTest/java/`.

## Build, Test, and Development Commands
Use JDK 21 and Android SDK 36. Run these commands from the repository root on Windows; use `./gradlew` on Unix:
- `.\gradlew.bat :app:assembleDebug`: build the debug APK.
- `.\gradlew.bat :app:installDebug`: install on a connected device or emulator; launch GymTracker from the device.
- `.\gradlew.bat testDebugUnitTest`: run local unit tests.
- `.\gradlew.bat connectedDebugAndroidTest`: run device tests on a connected device running API 29 or newer.
- `.\gradlew.bat lintDebug`: run Android Lint.

## Coding Style & Naming Conventions
Use four-space indentation and Kotlin idioms. Name classes and composables in PascalCase, functions and properties in camelCase, and Android resources in snake_case. Follow feature patterns such as `NewExerciseScreen`, `NewExerciseViewModel`, and `NewExerciseState`. Match the surrounding package declarations. Reuse convention plugins and version-catalog aliases. No dedicated formatter or Kotlin lint plugin is configured; use Android Studio formatting.

## Testing Guidelines
Existing tests are JUnit 4 and AndroidX starter examples; no coverage threshold is configured. Test dependencies and library instrumentation runners need wiring before these examples can reliably run. Add focused tests for repository behavior, state transitions, and database changes. Name classes `<Subject>Test` and methods descriptively, such as `createExercise_blankName_rejected`.

## Commit & Pull Request Guidelines
History uses short plain-language subjects: `Initial commit` and `Added basic modules`. Keep commits focused and subjects descriptive. PRs should explain behavior changes, link relevant issues, report validation and blockers, and include screenshots for UI changes.

## Configuration & Database Changes
Keep SDK paths in ignored `local.properties`; never commit credentials. Include exported Room schemas from `core/database/schemas/` with schema changes and provide migrations when changing existing databases.
