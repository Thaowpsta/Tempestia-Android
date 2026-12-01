<p align="center">
  <img src="app/src/main/res/drawable/tempestia_dark.png" alt="Tempestia Logo" width="120" height="120" style="border-radius: 24px;" />
</p>

<h1 align="center">Tempestia — Intuitive & Dynamic Android Weather App</h1>

<p align="center">
  <strong>Your atmospheric companion for real-time weather, hourly forecasts, and localized environmental insights.</strong>
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Platform-Android_7.0%2B_(API_24%2B)-3DDC84?logo=android&logoColor=white" alt="Platform" />
  <img src="https://img.shields.io/badge/Language-Kotlin_2.0%2B-7F52FF?logo=kotlin&logoColor=white" alt="Language" />
  <img src="https://img.shields.io/badge/UI-Jetpack_Compose_&_Material_3-4285F4?logo=jetpackcompose&logoColor=white" alt="UI" />
  <img src="https://img.shields.io/badge/Architecture-Clean_%2B_MVVM-blueviolet" alt="Architecture" />
  <img src="https://img.shields.io/badge/Persistence-Room_%2B_DataStore-orange" alt="Persistence" />
  <img src="https://img.shields.io/badge/Background-WorkManager_%2B_AlarmManager-brightgreen" alt="Background" />
  <img src="https://img.shields.io/badge/Version-1.0.0-blue" alt="Version" />
</p>

---

## 📖 About

**Tempestia** is a modern, feature-rich Android application designed to deliver precise, elegant, and real-time atmospheric information. Built with **Jetpack Compose** and clean **MVVM architecture**, Tempestia features a glassmorphic design system with dynamic particle Canvas animations (`AnimatedParticleBackground`), local persistence with **Room** and **Preferences DataStore**, and background task execution via **WorkManager** and **AlarmManager**. Whether you track local conditions using GPS, pinpoint a location on **Google Maps**, or monitor multiple cities worldwide, Tempestia keeps you effortlessly informed.

---

## ✨ Features at a Glance

| Feature | Description |
| :--- | :--- |
| 🌦️ **Real-Time Weather** | Live weather metrics including current temperature, feels-like index, atmospheric conditions, humidity, wind speed, visibility, and surface pressure. |
| ⏱️ **Hourly & 5-Day Forecasts** | Horizontal hourly forecast carousel and detailed 5-day weather breakdown with high/low temperature ranges and condition indicators. |
| 📍 **GPS & Map Location** | Automatic location acquisition via Google Play Services **FusedLocationProviderClient** or interactive location selection using **Google Maps API**. |
| 💖 **Favorite Locations** | Save, filter, and manage favorite cities. Persisted locally via **Room Database** with live weather previews and offline support. |
| 🔔 **Custom Weather Alerts & Alarms** | Scheduled severe weather monitoring using **WorkManager** and **AlarmManager** with options for full-screen alarm screens or system notifications. |
| 🔄 **Background Synchronization** | Periodic weather data polling and alert checking in the background using Android **WorkManager** (`WeatherAlertWorker`). |
| 🎨 **Dynamic Glassmorphic Theme** | Glassmorphic UI layout with custom blurred cards, particle background animations, and Material 3 design system. |
| 🌐 **Localization & RTL** | Full dual-language support (**English** and **Arabic**) with complete Right-to-Left (RTL) layout switching via Compose `LocalLayoutDirection`. |
| ⚙️ **Customizable Preferences** | Temperature units (°C / °F), wind speed units (m/s / mph), location mode (GPS vs. Map), and weather alert preferences saved in **DataStore**. |
| 📡 **Network Connection Monitoring** | Real-time network reachability tracking via `NetworkUtils` with graceful offline status banners and local Room cached data fallback. |

---

## 🖼️ Screenshots

<p align="center">
  <img src="docs/screenshots/Screenshot%202026-11-26%20at%2012.46.35%E2%80%AFPM.png" alt="Home Screen Dashboard" width="24%" />
  <img src="docs/screenshots/Screenshot%202026-11-26%20at%2012.47.02%E2%80%AFPM.png" alt="Hourly & 5-Day Forecast" width="24%" />
  <img src="docs/screenshots/Screenshot%202026-11-26%20at%2012.47.07%E2%80%AFPM.png" alt="Atmospheric Details" width="24%" />
  <img src="docs/screenshots/Screenshot%202026-11-26%20at%2012.47.11%E2%80%AFPM.png" alt="Night Mode Theme" width="24%" />
</p>

<p align="center">
  <img src="docs/screenshots/Screenshot%202026-11-26%20at%2012.47.21%E2%80%AFPM.png" alt="Favorites Screen" width="24%" />
  <img src="docs/screenshots/Screenshot%202026-11-26%20at%2012.47.31%E2%80%AFPM.png" alt="Add City Search" width="24%" />
  <img src="docs/screenshots/Screenshot%202026-11-26%20at%2012.48.47%E2%80%AFPM.png" alt="Add City Results" width="24%" />
  <img src="docs/screenshots/Screenshot%202026-11-26%20at%2012.49.20%E2%80%AFPM.png" alt="Settings Overview" width="24%" />
</p>

<p align="center">
  <img src="docs/screenshots/Screenshot%202026-11-26%20at%2012.49.56%E2%80%AFPM.png" alt="Language & Units Preferences" width="24%" />
  <img src="docs/screenshots/Screenshot%202026-11-26%20at%2012.50.22%E2%80%AFPM.png" alt="Notifications Setup" width="24%" />
  <img src="docs/screenshots/Screenshot%202026-11-26%20at%2012.50.42%E2%80%AFPM.png" alt="Arabic RTL Support" width="24%" />
  <img src="docs/screenshots/Screenshot%202026-11-26%20at%2012.51.57%E2%80%AFPM.png" alt="Offline Mode Alert" width="24%" />
</p>

---

## 🏗️ Architecture

Tempestia adheres to **Clean Architecture** principles combined with **MVVM (Model-View-ViewModel)** and **Kotlin Coroutines / Flow** for reactive data streaming. The architecture enforces clear layer separation — UI screens consume ViewModel states, ViewModels interact with the Repository, and the Repository coordinates between local databases (Room & DataStore) and remote API services (Retrofit).

### Module & Layer Dependency Graph

```
┌─────────────────────────────────────────────────────────┐
│                       Presentation                      │
│     (Jetpack Compose UI, ViewModels, Glassmorphism)     │
└────┬───────────────────────────────────────────────┬────┘
     │                                               │
     ▼                                               ▼
┌─────────────────────────┐              ┌────────────────────────┐
│         Domain          │              │     Infrastructure     │
│  (Data Models, Enums,   │ ◀─────────── │   (FusedLocation,      │
│   State Definitions)    │              │   NetworkUtils,        │
└────────────▲────────────┘              │   AlarmScheduler)      │
             │                           └────────────────────────┘
             │                                    
┌────────────┴────────────┐                        
│          Data           │                        
│ (WeatherRepository, API,│                        
│  Room DB, DataStore)    │                        
└─────────────────────────┘                        
```

### Layer Responsibilities

| Layer / Component | Responsibility | Depends On |
| :--- | :--- | :--- |
| **`Presentation`** | Jetpack Compose Screens (`HomeScreen`, `FavoritesScreen`, `AlertsScreen`, `SettingsScreen`, `OnboardingScreen`, `MapScreen`, `AlarmActivity`), ViewModels (`WeatherViewModel`, `FavoritesViewModel`, `AlertsViewModel`, `SettingsViewModel`, `OnboardingViewModel`), custom UI components | ViewModels, StateFlow, Coroutines |
| **`Domain`** | Data classes (`WeatherResponse`, `FavoriteCity`, `Alert`, `GeoResponse`), Enums (`AlertLevel`, `NotificationType`, `LocationFetchState`), State structures (`WeatherState`, `FavoriteWeatherState`) | Standard Kotlin Libraries |
| **`Data`** | REST API service via Retrofit & Gson (`WeatherService`, `RetrofitClient`), Room persistence (`AppDatabase`, `FavoriteCityDao`, `AlertsDao`), DataStore (`SettingsPreferences`), `WeatherRepository` | Retrofit, Room, DataStore |
| **`Infrastructure`** | FusedLocation tracking (`LocationDataSource`), network monitoring (`NetworkUtils`), background workers (`WeatherAlertWorker`), alarm triggers (`AlarmReceiver`, `AlarmScheduler`) | WorkManager, AlarmManager, Play Services Location |

### MVVM Data Flow

```
User Action ──▶ Compose Screen ──▶ ViewModel ──▶ WeatherRepository ──▶ Local Room / DataStore / Remote API
                                     │                                         │
                                     ◀────────── StateFlow / Flow ─────────────┘
                                     │
                                ┌────┴────┐
                                ▼         ▼
                              State     Effect
                             (Data)    (Toast /
                                │      Navigation)
                                ▼
                            UI Render
```

---

## 📂 Project Structure

```
Tempestia-Android/
├── app/
│   ├── build.gradle.kts                  # App module dependencies & build configuration
│   ├── proguard-rules.pro                # ProGuard rules for release builds
│   └── src/
│       ├── androidTest/                  # Instrumentation & DAO integration tests
│       │   └── java/com/example/tempestia/
│       │       ├── data/alerts/dataSource/local/AlertsDaoTest.kt
│       │       ├── data/favorites/dataSource/local/FavoriteCityDaoTest.kt
│       │       └── ui/alerts/worker/WeatherAlertWorkerTest.kt
│       │
│       └── main/
│           ├── AndroidManifest.xml       # Permissions, Services, AlarmActivity, Receiver
│           ├── java/com/example/tempestia/
│           │   ├── MainActivity.kt       # Application single-activity entry point & Compose Host
│           │   │
│           │   ├── data/                 # Data Layer & Sources
│           │   │   ├── db/               # Room Database configuration
│           │   │   │   └── AppDatabase.kt
│           │   │   ├── favorites/        # Favorite locations data models & DAOs
│           │   │   │   ├── dataSource/local/
│           │   │   │   │   ├── FavoriteCityDao.kt
│           │   │   │   │   └── FavoritesLocalDatasource.kt
│           │   │   │   └── model/FavoriteCity.kt
│           │   │   ├── network/          # Retrofit REST client & API definitions
│           │   │   │   ├── RetrofitClient.kt
│           │   │   │   └── WeatherService.kt
│           │   │   ├── settings/         # DataStore preferences & location data sources
│           │   │   │   └── dataSource/locale/
│           │   │   │       ├── LocationDataSource.kt
│           │   │   │       └── dataStore.kt
│           │   │   ├── weather/          # Weather remote/local data sources & models
│           │   │   │   ├── dataSource/local/ (AlertsDao, AlertsLocalDatasource)
│           │   │   │   ├── dataSource/remote/ (WeatherRemoteDatasource)
│           │   │   │   └── model/ (Alert, AlertLevel, GeoResponse, WeatherResponse, forecast)
│           │   │   └── WeatherRepository.kt # Central Repository pattern coordinator
│           │   │
│           │   ├── ui/                   # Presentation Layer (MVVM & Compose)
│           │   │   ├── alerts/           # Weather alerts feature
│           │   │   │   ├── view/ (AlarmActivity.kt, AlertsScreen.kt)
│           │   │   │   ├── viewModel/ (AlertsViewModel.kt, SubscribedAlert.kt)
│           │   │   │   └── worker/ (AlarmReceiver.kt, AlarmScheduler.kt, WeatherAlertWorker.kt)
│           │   │   ├── favorites/        # Saved favorite cities management
│           │   │   │   ├── view/ (FavoritesScreen.kt)
│           │   │   │   └── viewModel/ (FavoritesViewModel.kt, FavoriteWeatherState.kt)
│           │   │   ├── home/             # Main dashboard & weather breakdown
│           │   │   │   ├── view/ (HomeScreen.kt, WeatherDashboard.kt, ErrorScreen.kt)
│           │   │   │   │   └── components/ (AtmosphericCard, DailyForecastSection, HourlyForecastSection...)
│           │   │   │   └── viewModel/ (WeatherViewModel.kt, WeatherState.kt)
│           │   │   ├── navigations/      # Navigation bar & screen route definitions
│           │   │   │   └── AppDestinations.kt
│           │   │   ├── onboarding/       # Splash, permissions & map location selector
│           │   │   │   ├── view/ (OnboardingScreen.kt, MapScreen.kt, VideoIntroScreen.kt)
│           │   │   │   └── viewModel/ (OnboardingViewModel.kt)
│           │   │   └── settings/         # App preferences screen
│           │   │       ├── view/ (SettingsScreen.kt)
│           │   │       └── viewModel/ (SettingsViewModel.kt, SettingsPreferences.kt)
│           │   │
│           │   ├── theme/                # Material 3 Color, Type & Theme styling
│           │   │   ├── Color.kt
│           │   │   ├── Theme.kt
│           │   │   └── Type.kt
│           │   │
│           │   └── utils/                # Utilities & Visual Canvas Components
│           │       ├── AnimatedParticleBackground.kt # Floating particle Canvas graphics
│           │       ├── NetworkUtils.kt   # Live network connection status listener
│           │       ├── TempestiaColors.kt # Custom glassmorphism colors
│           │       └── getWeatherEmoji.kt
│           │
│           └── res/                      # Drawables, mipmaps, strings, and assets
│
└── README.md                             # Repository documentation
```

---

## 🔐 Data & Networking Flow

Tempestia communicates with **OpenWeatherMap API** via standard `Retrofit2` and `Gson` converter with Kotlin Coroutines:

```
┌─────────────────────────┐      Coordinate Query      ┌─────────────────────────┐
│  LocationDataSource /   │ ─────────────────────────▶ │    WeatherRepository    │
│  Google Maps Picker     │                            └────────────┬────────────┘
└─────────────────────────┘                                         │
                                                                    ▼
                                                       ┌─────────────────────────┐
                                                       │   OpenWeatherMap REST   │
                                                       │  (/data/2.5/forecast)   │
                                                       └────────────┬────────────┘
                                                                    │
                                                                    ▼
                                                       ┌─────────────────────────┐
                                                       │     WeatherResponse     │
                                                       │     (Retrofit DTO)      │
                                                       └────────────┬────────────┘
                                                                    │
                                                                    ▼
                                                       ┌─────────────────────────┐
                                                       │  Local Room Caching &   │
                                                       │  DataStore Sync         │
                                                       └────────────┬────────────┘
                                                                    │
                                                                    ▼
                                                       ┌─────────────────────────┐
                                                       │     StateFlow State     │
                                                       │  (Jetpack Compose UI)   │
                                                       └─────────────────────────┘
```

---

## 📱 Screen-by-Screen Breakdown

### 1. Onboarding & Map Location Selector
- Animated Splash Screen & intro overview
- Explicit Location permission request handling
- Interactive **Google Maps** integration to choose custom location coordinates by pin drop

### 2. Home / Weather Dashboard
- Location header showcasing current city name & country
- Live temperature, high/low range, and condition description
- Hourly forecast carousel with weather icons and temperature readings
- 5-day weather forecast list with interactive detailed view
- Atmospheric metrics grid: Visibility, Humidity, Wind Speed, Pressure, and Clouds

### 3. Favorites Screen
- Live search bar to search and add cities globally
- Saved cities list backed by local **Room Database** persistence
- Instant temperature and condition summary cards for each favorite location
- Interactive detail modal and click-to-view weather details
- Offline notification indicator when internet connection is lost

### 4. Weather Alerts & Alarms
- Schedule custom weather condition triggers (e.g., Rain, Thunderstorm, Snow)
- Select notification preference: System Notification or Full-Screen Alarm Activity (`AlarmActivity`)
- Background polling handled seamlessly via **WorkManager** (`WeatherAlertWorker`) and **AlarmManager**

### 5. Settings Screen
- **Temperature Units**: Toggle between Celsius (°C) and Fahrenheit (°F)
- **Wind Speed Units**: Toggle between Meter/Sec (m/s) and Miles/Hour (mph)
- **Location Method**: Choose between automatic GPS location and manual Map pin location
- **Language**: Switch between English and Arabic (supports full RTL layout restructuring)
- Saved preferences instantly synced via **DataStore Preferences**

---

## 🧩 Tech Stack & Dependencies

### Frameworks & SDKs

| Framework | Version | Purpose |
| :--- | :--- | :--- |
| ![Android](https://img.shields.io/badge/Android-7.0%2B_(API_24%2B)-3DDC84?logo=android&logoColor=white) | `API 24+` | Target Android Platform (Compile SDK 36, Target SDK 35) |
| ![Kotlin](https://img.shields.io/badge/Kotlin-2.0%2B-7F52FF?logo=kotlin&logoColor=white) | `2.0+` | Primary programming language |
| ![Jetpack Compose](https://img.shields.io/badge/Jetpack_Compose-Material_3-4285F4?logo=jetpackcompose&logoColor=white) | `Compose BOM` | Declarative user interface framework |
| ![Room](https://img.shields.io/badge/Room-2.6.1-blue) | `2.6.1` | Local SQLite ORM database for favorite cities & alerts caching |
| ![DataStore](https://img.shields.io/badge/DataStore-1.1.3-orange) | `1.1.3` | Reactive preference storage for app settings |
| ![WorkManager](https://img.shields.io/badge/WorkManager-2.9.0-brightgreen) | `2.9.0` | Reliable background processing for scheduled weather alerts |
| ![Google Play Services](https://img.shields.io/badge/Play_Services-Location_&_Maps-red) | `21.1.0` | Fused Location Provider and Google Maps Compose Integration |

### Third-Party Libraries

| Library | Version | Purpose |
| :--- | :--- | :--- |
| **Retrofit 2** | `3.0.0` | Type-safe HTTP client for Android to consume OpenWeatherMap REST APIs |
| **Gson Converter** | `2.9.0` | JSON parsing and DTO serialization/deserialization |
| **Kotlin Coroutines** | `1.7.3` | Asynchronous programming, reactive Flow streams, and thread management |
| **Google Maps Compose** | `4.3.3` | Jetpack Compose wrapper for interactive map views |
| **MockK & JUnit** | `1.13.8` | Unit testing and mocking library for ViewModel & Worker verification |

---

## 🛠️ Architecture & Core Components

| Component | Class / Struct | Purpose |
| :--- | :--- | :--- |
| **App Main Activity** | `MainActivity` | Single activity host managing navigation destinations & theme configuration |
| **ViewModels** | `WeatherViewModel`, `FavoritesViewModel`, `AlertsViewModel`, `SettingsViewModel` | Encapsulates state logic and manages asynchronous data streams via `StateFlow` |
| **Data Repository** | `WeatherRepository` | Single source of truth coordinating local Room DB, DataStore, and Retrofit network requests |
| **Local Database** | `AppDatabase` | Room database provider instantiating `FavoriteCityDao` and `AlertsDao` |
| **Background Sync** | `WeatherAlertWorker` | WorkManager worker performing periodic weather checks for active alerts |
| **Alarm Scheduler** | `AlarmScheduler` & `AlarmReceiver` | AlarmManager engine triggering system alarms and launching `AlarmActivity` |
| **Network Client** | `RetrofitClient` & `WeatherService` | Configures HTTP connection logging and API endpoint routing |

---

## 🌍 Localization & Accessibility

Tempestia provides native dual-language support:

- 🇺🇸 **English**
- 🇸🇦 **Arabic** (`العربية`)

Includes dynamic layout adaptation supporting **RTL (Right-to-Left)** layout directions when Arabic language is selected using Compose `LocalLayoutDirection`.

---

## 🎨 Design System

Tempestia features a custom **Glassmorphic Design System**:

- **Color Palette**: Dark ambient atmospheric backgrounds (`TempestiaColors`), vibrant accents, and translucent frosted glass cards.
- **Particle Graphics**: `AnimatedParticleBackground` generating floating particle physics using Compose `Canvas`.
- **Material 3 Theme**: Fully customized Material 3 theme typography, colors, and adaptive navigation bars.

---

## 🚀 Getting Started

### Prerequisites

- **Android Studio** (Ladybug / 2024.2.1 or newer recommended)
- **JDK 11** or newer
- **Android Device or Emulator** running API Level 24 (Android 7.0) or higher
- **OpenWeatherMap API Key** (Free tier from [OpenWeatherMap](https://openweathermap.org/api))
- **Google Maps API Key** (Configured via [Google Cloud Console](https://console.cloud.google.com/))

### Setup Instructions

1. **Clone the repository**
   ```bash
   git clone https://github.com/Thaowpsta/Tempestia.git
   cd Tempestia-Android
   ```

2. **Configure API Keys**
   Create a `local.properties` file in the project root directory (if not already present) and add your keys:
   ```properties
   WEATHER_API_KEY=your_openweathermap_api_key_here
   MAPS_API_KEY=your_google_maps_api_key_here
   ```

3. **Open in Android Studio**
   Open Android Studio and choose **Open an Existing Project**, then select the `Tempestia-Android` directory.

4. **Sync & Build**
   Sync project with Gradle files (`File > Sync Project with Gradle Files`) and press `Shift + F10` (or click **Run**) to build and launch Tempestia on your emulator or connected device.

---

## 📐 Development Guidelines

### Branch Naming Convention
```
<type>/<description>       e.g. feature/location-picker
<type>/<ticket>-<desc>     e.g. feature/TEMP-101-favorite-cities
```
Types: `feature/` · `bugfix/` · `hotfix/` · `refactor/` · `docs/` · `test/` · `chore/`

### Coding Standards
- ✅ Follow Clean Architecture boundaries — Composables should only interact with ViewModels
- ✅ Use Kotlin Coroutines & `StateFlow` for state management and UI observation
- ✅ Utilize `WeatherRepository` as the single source of truth for weather data
- ✅ Handle network state gracefully with user feedback toasts and cached local fallback
- ✅ Ensure all UI strings utilize string resources (`stringResource(R.string.id)`) for dual-language RTL localization support

---

## 🤝 Contributing

1. Fork the repository
2. Create your feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

---

## 📄 License

This project was developed as part of the **ITI (Information Technology Institute)** program.

---

<p align="center">
  <b>Built with ❤️ using Kotlin, Jetpack Compose, and Coroutines</b>
</p>
