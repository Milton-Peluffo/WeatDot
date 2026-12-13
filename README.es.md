<p align="center">
  <img src="assets/icon.png" alt="WeatDot icon" width="110">
</p>

<p align="center">
  <img src="assets/banner/banner.es.png" alt="WeatDot, app del clima para Android" width="100%">
</p>

<p align="center">
  <a href="README.md">English</a> · <b>Español</b>
</p>

<p align="center">
  <img alt="Plataforma" src="https://img.shields.io/badge/plataforma-Android-3DDC84?style=for-the-badge&logo=android&logoColor=white">
  <img alt="Kotlin" src="https://img.shields.io/badge/Kotlin-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white">
  <img alt="Jetpack Compose" src="https://img.shields.io/badge/Jetpack%20Compose-4285F4?style=for-the-badge&logo=jetpackcompose&logoColor=white">
  <img alt="Open-Meteo" src="https://img.shields.io/badge/data-Open--Meteo-ff2a2a?style=for-the-badge">
</p>

<h1 align="center">WeatDot</h1>
<p align="center"><b>Clima minimalista, dibujado con puntos.</b><br>Simple y elegante.</p>

<p align="center">
  <img src="assets/hero.es.png" alt="Pantallas de WeatDot" width="85%">
</p>

---

## ¿Qué es WeatDot?

WeatDot es una app que te muestra el clima de una forma distinta. En el centro de la pantalla, el cielo cobra vida con un arte animado de puntos de pixeles que convierte nubes, lluvia y sol en una pequeña obra visual animada. Junto a ella, la temperatura de tu ciudad, sin ruido ni distracciones.

Desliza hacia arriba y verás todo lo que necesitas: humedad, viento, presión, el pronóstico de hoy hora por hora y el pronostico de los próximos siete días.

## Capturas

<table align="center"><tr>
<td align="center" width="50%"><img src="assets/screenshots/home.png" width="260" alt="Clima en vivo"><br><sub><b>Clima en vivo</b></sub></td>
<td align="center" width="50%"><img src="assets/screenshots/forecast.png" width="260" alt="Pronóstico por hora y de 7 días"><br><sub><b>Pronóstico por hora y de 7 días</b></sub></td>
</tr></table>

## Funciones

| | |
|---|---|
| **Clima en vivo** | Tu ciudad, la temperatura actual y el cielo, justo al centro. |
| **Arte animado de puntos** | El clima se dibuja como una ilustración animada de puntos de pixeles que cambia con el cielo. |
| **Detalles del clima** | Humedad, velocidad del viento y presión atmosférica de un vistazo. |
| **Pronóstico por hora** | Mira cómo avanza el día, hora a hora. |
| **Pronóstico de 7 días** | Temperaturas máximas y mínimas de toda la semana, con un ícono claro para cada condición. |
| **Tu ubicación** | Usa tu ubicación por GPS una sola vez, y la app recuerda el lugar que guardaste. |
| **Desliza para actualizar** | Desliza hacia abajo para obtener el último pronóstico cuando quieras. |
| **Caché local** | El último pronóstico se guarda en el dispositivo, así que la app siempre tiene algo para mostrar al instante, incluso sin conexión. |
| **Diseño distinto** | Oscuro y minimalista, con una tipografía de puntos y un acento elegante. |

## Cómo funciona

WeatDot sigue **Clean Architecture** con tres capas, **MVVM** en la capa de presentación y un flujo de datos unidireccional: la interfaz envía acciones hacia abajo y observa el estado que sube de vuelta.

<p align="center">
  <img src="assets/diagrams/architecture.svg" alt="Diagrama de arquitectura de WeatDot" width="100%">
</p>

- **Presentación.** Pantallas en Jetpack Compose con Material 3. El `MainViewViewModel` guarda el estado de la interfaz, gestiona los permisos de ubicación y la actualización, y sincroniza el clima con Kotlin Flows.
- **Dominio.** Kotlin puro sin dependencias de Android: los modelos de clima y ubicación, los contratos de los repositorios y un caso de uso por operación (`FetchWeather`, `GetWeatherFlow`, `GetLocation`, `GetSavedLocation`, `SaveLocation`, `GetCityAndCountry`).
- **Datos.** Implementaciones de repositorios que combinan fuentes remotas (Retrofit con Open-Meteo para el pronóstico y BigDataCloud para la geocodificación inversa) y almacenamiento local (Room y Preferences DataStore). Un `WeatherMapper` traduce los datos de la API, las entidades de la base de datos y los modelos de dominio. La ubicación viene del Fused Location Provider.
- **Inyección de dependencias.** Dagger Hilt, con módulos para la app, la base de datos y el rastreador de ubicación.

### Qué pasa cuando abres la app

<p align="center">
  <img src="assets/diagrams/weather-flow.svg" alt="Flujo al cargar el clima" width="100%">
</p>

El ViewModel obtiene tu ubicación, un caso de uso le pide el pronóstico al repositorio, y el repositorio lo solicita a Open-Meteo y lo guarda en Room. Como la pantalla observa los datos locales, puede mostrar el pronóstico guardado al instante y actualizarse sola apenas llegan datos nuevos.

## Tecnologías

| Área | Herramientas |
|---|---|
| Lenguaje | Kotlin, Coroutines, Flow |
| Interfaz | Jetpack Compose, Material 3 |
| Arquitectura | Clean Architecture, MVVM, flujo de datos unidireccional |
| Inyección de dependencias | Dagger Hilt |
| Red | Retrofit, Gson, Open-Meteo, BigDataCloud |
| Almacenamiento | Room, Preferences DataStore |
| Ubicación | Google Play Services, Fused Location Provider |
| Animación y tipografía | Lottie, NDot y una tipografía mono técnica |

### Configuración de compilación

| | |
|---|---|
| Android Gradle Plugin | 9.4.1 |
| Kotlin | 2.4.21 |
| Compose BOM | 2026.09.00 |
| Min SDK | 26 |
| Target / Compile SDK | 37 |

## Estructura del proyecto

```
app/src/main/java/com/tomillabs/weatdot/           
├── core/
│   ├── domain/                  # Reglas de negocio
│   │   ├── model/               # WeatherInfo, UserLocation, WeatherType…
│   │   ├── repository/          # WeatherRepository, LocationRepository (interfaces)
│   │   ├── location/            # LocationTracker (interfaz)
│   │   └── use_case/            # AppUseCases Wrapper y casos de uso individuales
│   ├── data/
│   │   ├── remote/              # WeatherApi, GeocodingApi (Retrofit) + DTOs
│   │   ├── local/               # Room y DataStore
│   │   ├── repository/          # WeatherRepositoryImpl, LocationRepositoryImpl
│   │   ├── location/            # DefaultLocationTracker
│   │   └── mapper/              # WeatherMapper
│   ├── di/                      # AppModule, DatabaseModule, LocationModule
│   └── presentation/components/ # Componentes de UI reutilizables
├── features/
│   └── mainview/presentation/   # Pantalla principal, ViewModel, UiState y componentes                    
│       └── preferences          # Bottomsheet de preferencias, ViewModel, UiState
└── ui/theme/                    # íconos, tema y herramientas de UI
```

## Diseño

Una interfaz oscura y minimalista construida alrededor de un look de puntos estilo Nothing OS: la tipografía punteada para los títulos y las temperaturas, una fuente mono técnica para el resto y un único acento rojo. Las ilustraciónes principales están diseñadas con puntos en formato SVG y todas son animadas.

Todos los recursos visuales de este repositorio están en [`assets/`](assets): el ícono, el banner, las capturas de tienda y los diagramas.

## Estado

WeatDot está en desarrollo activo y todo está sujeto a cambios. Pronto estará disponible en la Play Store.

---

## Créditos y datos

- Datos meteorológicos de [Open-Meteo](https://open-meteo.com/).
- Geocodificación inversa de [BigDataCloud](https://www.bigdatacloud.com/).
- Fuente de letra punteada de [Online web fonts](http://www.onlinewebfonts.com).
- Fuente de letra punteada de [Online web fonts](http://www.onlinewebfonts.com).
- Fuente Tech Mono de [Fonts Google](https://fonts.google.com/specimen/Share+Tech+Mono?preview.script=Latn).
- Los iconos SVG originales y las animaciones de puntos son de mi propiedad.

<p align="center"><sub>WeatDot · App del clima para Android · By Tomil Labs</sub></p>
