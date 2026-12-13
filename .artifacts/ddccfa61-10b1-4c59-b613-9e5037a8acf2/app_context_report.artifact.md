# Weatdot Android App - Architecture & Codebase Context Report

> **Purpose:** This document provides a comprehensive technical overview of the **Weatdot** Android application architecture, data flow, layers, modules, and component design, formatted specifically as a context guide for AI assistants.

---

## 1. Project Overview

* **Application Name:** Weatdot (`com.tomillabs.weatdot`)
* **Type:** Open-source Android Weather Application
* **Architecture:** Clean Architecture + MVVM (Model-View-ViewModel) + Unidirectional Data Flow (UDF)
* **UI Toolkit:** Jetpack Compose & Material 3
* **Dependency Injection:** Dagger Hilt
* **Local Persistence:** Room Database & Jetpack DataStore Preferences
* **Networking:** Retrofit with Gson converter (Open-Meteo & Open-Meteo Geocoding APIs)
* **Location Services:** Google Play Services Location & FusedLocationProviderClient
* **Concurrency:** Kotlin Coroutines & Flow (`StateFlow`, `SharedFlow`)

---

## 2. High-Level Architecture & Layering

Weatdot strictly follows **Clean Architecture** principles separated into two main domains (`core` and `features`), adhering to the dependency inversion rule (Domain layer has no external dependencies).

```mermaid
graph TD
    UI[UI / Presentation Layer (Jetpack Compose)] --> VM[ViewModel (StateFlow)]
    VM --> UC[Domain Layer (Use Cases)]
    UC --> REPO[Data Layer (Repositories)]
    REPO --> DS_REMOTE[Remote Data Source (Retrofit API)]
    REPO --> DS_LOCAL[Local Data Source (Room DB & DataStore)]
```

### Layer Breakdown:
1. **Domain Layer (`core/domain/`)**:
   * Contains pure business models, repository interfaces, and use cases.
   * Completely independent of Android framework or UI concerns.
2. **Data Layer (`core/data/`)**:
   * Implements repository interfaces defined in domain.
   * Manages data sources: Remote (Retrofit APIs), Local (Room Database & DataStore Preferences), and Location Tracker.
   * Contains mappers to translate DTOs/Entities into Domain models.
3. **Presentation / UI Layer (`features/` & `core/presentation/`)**:
   * Jetpack Compose UI components, Screens, ViewModels, and UI States (`StateFlow`).
   * Follows Stateless/Stateful composable separation.

---

## 3. Detailed Component Breakdown

### A. Core Domain Layer (`core/domain/`)
* **Models (`core/domain/model/`)**:
  * `WeatherInfo`: Aggregates current weather, hourly forecast, and daily forecast.
  * `CurrentWeather`: Temperature, humidity, wind speed, surface pressure, weather type.
  * `DailyWeather`: Day name, min/max temperature, weather type, `isToday`.
  * `HourlyWeather`: Time, temperature, weather type.
  * `WeatherType`: Enum/sealed classification mapping weather codes to descriptions, icons, and Lottie animations.
  * `UserLocation`, `Coordinates`: Location representation.
* **Repositories (`core/domain/repository/`)**:
  * `WeatherRepository`: Fetches weather data for given coordinates.
  * `LocationRepository`: Manages current GPS location and saved location preferences.
* **Use Cases (`core/domain/use_case/`)**:
  * Encapsulate individual business operations: `FetchWeatherUseCase`, `GetCityAndCountryUseCase`, `GetLocationUseCase`, `GetSavedLocationUseCase`, `GetWeatherFlowUseCase`, `SaveLocationUseCase`.

### B. Core Data Layer (`core/data/`)
* **Remote (`core/data/remote/`)**:
  * `WeatherApi`: Retrofit interface for Open-Meteo weather forecasts.
  * `GeocodingApi`: Retrofit interface for reverse geocoding (city and country names).
  * `ApiConstants`: Base URLs and default parameters.
* **Local Persistence (`core/data/local/`)**:
  * **Room Database (`database/`)**: `WeatherDatabase`, `WeatherDao`, Entities (`WeatherEntity`, `HourlyWeatherEntity`, `DailyWeatherEntity`), and `RoomTypeConverters`.
  * **Preferences (`preferences/`)**: `LocationPreferences` built on Jetpack DataStore Preferences.
* **Location (`core/data/location/`)**:
  * `DefaultLocationTracker`: Uses Google Play Services `FusedLocationProviderClient`.
* **Repositories Impl (`core/data/repository/`)**:
  * `WeatherRepositoryImpl`, `LocationRepositoryImpl`.
* **Mappers (`core/data/mapper/`)**:
  * `WeatherMapper`: Translates between Retrofit DTOs, Room Entities, and Domain models.

### C. Presentation Layer & Features (`features/` & `core/presentation/`)
* **MainView Feature (`features/mainview/presentation/`)**:
  * `MainViewScreen`: Stateful and stateless composables displaying current weather header, weather info cards (Humidity, Wind Speed, Pressure), hourly forecast `LazyRow`, and 7-day daily forecast `Column`.
  * `MainViewViewModel`: Manages `MainViewUiState`, handles location permissions, location fetching, pull-to-refresh actions, and weather synchronization using Kotlin Flows.
  * `MainViewScreenState`, `MainViewUiState`.
  * **Preferences Bottom Sheet**: `AppPreferencesBottomSheet` showing play store rating link, terms, and dynamic app version (`BuildConfig.VERSION_NAME`).
* **Design System & Components (`core/presentation/components/`)**:
  * Custom buttons, chips, dialogs, bottom sheets, list items (`AppListItem`), scaffolds, text components (`Texts`), spacers, and top bars.
  * **Theme (`ui/theme/`)**: Material 3 theme, custom typography (`NDotFontFamily`, `TechMonoFontFamily`), colors, alpha values, and drawables.

---

## 4. Dependency Injection (Dagger Hilt)

* `AppModule`: Provides Retrofit instances, dispatchers, and global singletons.
* `DatabaseModule`: Provides Room database instance and DAOs.
* `LocationModule`: Provides `FusedLocationProviderClient` and `LocationTracker` bindings.

---

## 5. Build Configuration & Gradle Setup

* **Android Gradle Plugin (AGP):** 9.4.1
* **Kotlin:** 2.4.21
* **Compose BOM:** 2026.09.00
* **Min SDK:** 26, **Target/Compile SDK:** 37
* **Build Features:** Compose enabled, BuildConfig enabled.
* **Release Build Type:** `isMinifyEnabled = false` (ProGuard / R8 minification explicitly disabled to ensure runtime stability), with native debug symbols enabled (`ndk { debugSymbolLevel = "SYMBOL_TABLE" }`).
