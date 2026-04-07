# Tempestia ⛅️

Tempestia is a robust and feature-rich Android weather application designed to keep you updated with the latest meteorological conditions. Built entirely in Kotlin and following the MVVM architecture, it provides an intuitive user experience with accurate forecasts, location tracking, and severe weather alerts. 

## ✨ Features

* **Real-time Weather:** Instantly fetch the current weather for your exact location using GPS or by dropping a pin on the map.
* **5-Day Forecast:** Plan ahead with a detailed and accurate 5-day weather forecast.
* **Favorite Locations:** Easily search, save, and manage a list of your favorite cities to keep track of their weather at a glance.
* **Weather Alerts:** Set up custom weather alerts and get notified about specific conditions so you are never caught off guard.
* **Offline Support:** Stay informed even without an internet connection. Tempestia caches the latest weather data locally so you can view your forecasts offline.

## 🛠 Tech Stack

Tempestia is built utilizing modern Android development tools and libraries:

* **[Kotlin](https://kotlinlang.org/):** 100% Kotlin, taking advantage of its expressive syntax and safety features.
* **Architecture:** MVVM (Model-View-ViewModel) for a clean, modular, and testable codebase.
* **[Coroutines](https://kotlinlang.org/docs/coroutines-overview.html):** For clean, efficient, and non-blocking asynchronous programming.
* **[Retrofit](https://square.github.io/retrofit/):** A type-safe HTTP client for Android used to consume the weather API.
* **[Room](https://developer.android.com/training/data-storage/room):** An SQLite object mapping library for robust local data caching and offline support.
* **[WorkManager](https://developer.android.com/topic/libraries/architecture/workmanager):** Used to reliably schedule and handle background tasks, such as triggering weather alerts.
* **Google Maps API:** Integrated for interactive map features and location selection.
* **[OpenWeatherMap API](https://openweathermap.org/api):** The reliable data source powering all real-time and forecasted weather information.

## 🚀 Getting Started

### Prerequisites
* Android Studio (Latest version recommended)
* An API Key from [OpenWeatherMap](https://openweathermap.org/api)
* A Google Maps API Key

### Installation
1. **Clone the repository:**
   ```bash
   git clone [https://github.com/Thaowpsta/Tempestia.git](https://github.com/Thaowpsta/Tempestia.git)
