# MatrixApp

An Android application that showcases top Free and Paid apps, with the ability to mark favorites. Built with a clean, modular architecture using Kotlin, Coroutines/Flow, Room, Retrofit, and a simple DI layer.

Current local date/time: 2025-11-04 10:21

## Features
- Browse Top Free apps
- Browse Top Paid apps
- Mark/Unmark apps as Favorite
- Favorites screen
- Pulls from remote API and caches locally for offline support
- Parallel background refresh on startup

## Tech Stack
- Language: Kotlin
- UI: Android Views/Fragments + RecyclerView
- Async: Kotlin Coroutines + Flow
- Data: Room (local), Retrofit (remote)
- DI: Simple Koin/Hilt-like custom DI module (project-specific)
- Build: Gradle Kotlin DSL

## Modules
- `app`: Android application entry point, manifests, theming
- `presentation`: UI layer (Activities, Fragments, ViewModels, Adapters)
- `domain`: Use cases, entities, repository contracts
- `data`: Repository implementation, Room database, Retrofit API
- `di`: Dependency wiring for modules

## Architecture
- Clean, layered approach with clear boundaries between Presentation, Domain, and Data.
- Unidirectional data flow from Data -> Domain -> Presentation.
- UseCases expose Flows for reactive UI updates.

## Notable Classes
- Presentation
  - `HomeViewModel` observes free/paid apps, handles favorites, and triggers parallel refresh
  - `FavoritesViewModel` provides favorite items state
  - Fragments and adapters in `presentation/src/main/java/com/app/presentation/*`
- Domain
  - Use cases: `FetchFreeAppsUseCase`, `FetchPaidAppsUseCase`, `RefreshFreeAppsUseCase`, `RefreshPaidAppsUseCase`, `UpdateFavoriteStatusUseCase`
- Data
  - Room database and DAOs under `data/src/main/java/com/app/data/local/room`
  - Retrofit API under `data/src/main/java/com/app/data/remote`

## Getting Started
### Prerequisites
- Android Studio (Giraffe or newer recommended)
- JDK 17 (see `gradle.properties`/wrapper for exact toolchain)
- Android SDK with latest build tools

### Build & Run
1. Open the project in Android Studio: `File -> Open` and select the project root.
2. Let Gradle sync finish.
3. Choose a device/emulator running Android 6.0+.
4. Run the `app` configuration.

### Command line
- Mac/Linux: `./gradlew assembleDebug`
- Windows: `gradlew.bat assembleDebug`

APK output will be under `app/build/outputs/apk/`.

## Configuration
- Network/API endpoints are defined in `data/remote/retrofit` (e.g., `AppStoreApi.kt`).
- Room schema is defined under `data/local/room`.

## Testing
- Unit tests live under each module's `src/test`.
- Run from Android Studio or via CLI: `./gradlew test`.

## Folder Structure (excerpt)
```
app/
 data/
 domain/
 di/
 presentation/
```

## License
This project currently does not include an explicit license. Add one if needed (e.g., MIT, Apache-2.0).

## Contributing
- Fork the repo and create a feature branch.
- Keep changes minimal and focused.
- Open a PR with a clear description and screenshots when applicable.
