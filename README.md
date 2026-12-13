<p align="center">
  <img src="assets/icon.png" alt="WeatDot icon" width="110">
</p>

<p align="center">
  <img src="assets/banner/banner.png" alt="WeatDot, weather app for Android" width="100%">
</p>

<p align="center">
  <b>English</b> · <a href="README.es.md">Español</a>
</p>

<p align="center">
  <img alt="Platform" src="https://img.shields.io/badge/platform-Android-3DDC84?style=for-the-badge&logo=android&logoColor=white">
  <img alt="Kotlin" src="https://img.shields.io/badge/Kotlin-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white">
  <img alt="Jetpack Compose" src="https://img.shields.io/badge/Jetpack%20Compose-4285F4?style=for-the-badge&logo=jetpackcompose&logoColor=white">
  <img alt="Open-Meteo" src="https://img.shields.io/badge/data-Open--Meteo-ff2a2a?style=for-the-badge">
</p>

<h1 align="center">WeatDot</h1>
<p align="center"><b>Minimal weather, drawn in dots.</b><br>Simple and elegant.</p>

<p align="center">
  <img src="assets/hero.png" alt="WeatDot screens" width="85%">
</p>

---

## What is WeatDot?

WeatDot is an app that shows you the weather in a different way. At the center of the screen, the sky comes to life through animated pixel-dot art that turns clouds, rain and sun into a small animated visual piece. Next to it, your city's temperature, with no noise and no distractions.

Swipe up and you will see everything you need: humidity, wind, pressure, today's forecast hour by hour and the forecast for the next seven days.

## Screenshots

<table align="center"><tr>
<td align="center" width="50%"><img src="assets/screenshots/home.png" width="260" alt="Live conditions"><br><sub><b>Live conditions</b></sub></td>
<td align="center" width="50%"><img src="assets/screenshots/forecast.png" width="260" alt="Hourly and 7-day forecast"><br><sub><b>Hourly and 7-day forecast</b></sub></td>
</tr></table>

## Features

| | |
|---|---|
| **Live conditions** | Your city, the current temperature and the sky, front and center. |
| **Animated dot art** | The weather is drawn as an animated pixel-dot illustration that changes with the sky. |
| **Weather details** | Humidity, wind speed and atmospheric pressure at a glance. |
| **Hourly forecast** | See how the day unfolds, hour by hour. |
| **7-day forecast** | Maximum and minimum temperatures for the whole week, with a clear icon for every condition. |
| **Your location** | Uses your GPS location just once, and the app remembers the place you saved. |
| **Pull to refresh** | Pull down to get the latest forecast whenever you want. |
| **Local cache** | The last forecast is stored on the device, so the app always has something to show instantly, even without a connection. |
| **Distinct design** | Dark and minimal, with a dotted typeface and an elegant accent. |

## How it works

WeatDot follows **Clean Architecture** with three layers, **MVVM** in the presentation layer and a unidirectional data flow: the UI sends actions down and observes the state that flows back up.

<p align="center">
  <img src="assets/diagrams/architecture.svg" alt="WeatDot architecture diagram" width="100%">
</p>

- **Presentation.** Jetpack Compose screens with Material 3. The `MainViewViewModel` holds the UI state, handles location permissions and refresh, and syncs the weather using Kotlin Flows.
- **Domain.** Pure Kotlin with no Android dependencies: the weather and location models, the repository contracts and one use case per operation (`FetchWeather`, `GetWeatherFlow`, `GetLocation`, `GetSavedLocation`, `SaveLocation`, `GetCityAndCountry`).
- **Data.** Repository implementations that combine remote sources (Retrofit with Open-Meteo for the forecast and BigDataCloud for reverse geocoding) and local storage (Room and Preferences DataStore). A `WeatherMapper` translates API data, database entities and domain models. Location comes from the Fused Location Provider.
- **Dependency injection.** Dagger Hilt, with modules for the app, the database and the location tracker.

### What happens when you open the app

<p align="center">
  <img src="assets/diagrams/weather-flow.svg" alt="Flow when loading the weather" width="100%">
</p>

The ViewModel gets your location, a use case asks the repository for the forecast, and the repository requests it from Open-Meteo and saves it in Room. Because the screen observes the local data, it can show the saved forecast right away and update itself the moment fresh data arrives.

## Tech stack

| Area | Tools |
|---|---|
| Language | Kotlin, Coroutines, Flow |
| UI | Jetpack Compose, Material 3 |
| Architecture | Clean Architecture, MVVM, unidirectional data flow |
| Dependency injection | Dagger Hilt |
| Networking | Retrofit, Gson, Open-Meteo, BigDataCloud |
| Storage | Room, Preferences DataStore |
| Location | Google Play Services, Fused Location Provider |
| Animation and type | Lottie, NDot and a tech mono typeface |

### Build configuration

| | |
|---|---|
| Android Gradle Plugin | 9.4.1 |
| Kotlin | 2.4.21 |
| Compose BOM | 2026.09.00 |
| Min SDK | 26 |
| Target / Compile SDK | 37 |

## Project structure

```
app/src/main/java/com/tomillabs/weatdot/
├── core/
│   ├── domain/                  # Business rules
│   │   ├── model/               # WeatherInfo, UserLocation, WeatherType…
│   │   ├── repository/          # WeatherRepository, LocationRepository (interfaces)
│   │   ├── location/            # LocationTracker (interface)
│   │   └── use_case/            # AppUseCases wrapper and individual use cases
│   ├── data/
│   │   ├── remote/              # WeatherApi, GeocodingApi (Retrofit) + DTOs
│   │   ├── local/               # Room and DataStore
│   │   ├── repository/          # WeatherRepositoryImpl, LocationRepositoryImpl
│   │   ├── location/            # DefaultLocationTracker
│   │   └── mapper/              # WeatherMapper
│   ├── di/                      # AppModule, DatabaseModule, LocationModule
│   └── presentation/components/ # Reusable UI components
├── features/
│   └── mainview/presentation/   # Main screen, ViewModel, UiState and components
│       └── preferences          # Preferences bottom sheet, ViewModel, UiState
└── ui/theme/                    # icons, theme and UI tools
```

## Design

A dark, minimal interface built around a dot look in the style of Nothing OS: the dotted typeface for headlines and temperatures, a tech mono font for the rest and a single red accent. The main illustrations are designed with dots in SVG format and all of them are animated.

All the visuals in this repository are in [`assets/`](assets): the icon, the banner, store screenshots and diagrams.

## Status

WeatDot is under active development and everything is subject to change. It will soon be available on the Play Store.

---

## Credits and data

- Weather data from [Open-Meteo](https://open-meteo.com/).
- Reverse geocoding from [BigDataCloud](https://www.bigdatacloud.com/).
- Ndot 57 Aligned font from [Online web fonts](https://www.onlinewebfonts.com/download/d7a74ed36ff0603a3e41b6da32c47f03).
- Tech Mono font from [Fonts Google](https://fonts.google.com/specimen/Share+Tech+Mono?preview.script=Latn).
- Original SVG icons and dot animations are under my ownership.

<p align="center"><sub>WeatDot · Weather app for Android · By Tomil Labs</sub></p>
