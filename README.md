# Android Crypto News

![Kotlin](https://img.shields.io/badge/Kotlin-2.1.21-7F52FF?logo=kotlin&logoColor=white)
![Jetpack Compose](https://img.shields.io/badge/Jetpack%20Compose-Material%203-4285F4?logo=jetpackcompose&logoColor=white)
![Min SDK](https://img.shields.io/badge/Min%20SDK-26%20(Android%208.0)-3DDC84?logo=android&logoColor=white)
![Target SDK](https://img.shields.io/badge/Target%20SDK-36-3DDC84?logo=android&logoColor=white)
![License](https://img.shields.io/badge/License-MIT-blue.svg)

A modern Android cryptocurrency tracker and news application built with **Jetpack Compose**, **Clean Architecture**, **Hilt**, and **Ktor** (REST + WebSockets), powered by the [CryptoCompare API](https://min-api.cryptocompare.com/).

---

## Features

- **Top Cryptocurrencies (`TopList`)** — Browse top cryptocurrencies ranked by total tier volume with formatted USD prices, 24-hour price/percentage changes (color-coded green/red cards), and pull-to-refresh support.
- **Coin-Specific Crypto News (`News`)** — Tap any cryptocurrency from the list to view the latest related news articles, complete with source attribution, headlines, article summaries, and pull-to-refresh.
- **Real-Time Live Updates (`Live Updates Coins`)** — Connect to CryptoCompare's WebSocket streamer (`wss://streamer.cryptocompare.com/v2`) via the floating action button to receive live trade tick updates in real time.
- **Type-Safe Navigation & Error Handling** — Uses Kotlinx Serialization-based Compose Navigation routes (`Route.ListCoinRoute`, `Route.NewsRoute`, `Route.LiveCoinRoute`) and `SnackbarHost` feedback for network or API errors.

---

## UI Illustrations

> *Note: The images below are UI illustrations representing the app's screens.*

| TopList Screen | News Screen | Live Updates Screen |
| :---: | :---: | :---: |
| <img src="docs/images/toplist_screen.jpg" width="240" alt="TopList Screen UI" /> | <img src="docs/images/news_screen.jpg" width="240" alt="News Screen UI" /> | <img src="docs/images/live_coins_screen.jpg" width="240" alt="Live Updates Screen UI" /> |

---

## Tech Stack

| Category | Technology / Library |
| :--- | :--- |
| **Language** | Kotlin `2.1.21` (JVM Target 11) |
| **UI Framework** | Jetpack Compose (BOM `2025.08.01`), Material 3, Material Pull-Refresh |
| **Architecture** | Clean Architecture (Domain / Data / Presentation) + MVVM |
| **Dependency Injection** | Dagger Hilt `2.57.1` with KSP `2.1.21-2.0.1` |
| **Networking (REST & WS)** | Ktor Client `3.2.3` (OkHttp, CIO, Content Negotiation, WebSockets, Logging) |
| **Serialization** | `kotlinx.serialization-json` `1.8.1` |
| **Async / Reactive** | Kotlin Coroutines & Flow `1.10.2` |
| **Navigation** | Navigation Compose `2.9.3` (Type-safe routes) |
| **Image Loading** | Coil 3 (`3.3.0`) |
| **Build System** | Gradle Kotlin DSL, AGP `8.12.2`, Version Catalog (`libs.versions.toml`) |

---

## Architecture & Project Structure

The project follows **Clean Architecture** separated into `core`, `crypto`, `app`, and `di` packages under `org.riezki.cryptonews`:

```text
app/src/main/java/org/riezki/cryptonews/
├── app/
│   ├── CryptoApp.kt                  # Hilt Application class
│   ├── MainActivity.kt               # Single-activity entry point & NavHost
│   └── route/
│       └── Route.kt                  # Type-safe navigation destinations
├── core/
│   ├── data/
│   │   ├── HttpClientExt.kt          # Safe Ktor response & error mapping
│   │   ├── HttpClientFactory.kt      # Ktor OkHttp client + WebSockets + JSON config
│   │   └── Secrets.kt                # BuildConfig API key accessor
│   ├── domain/
│   │   ├── AppResult.kt              # Result wrapper (Success / Error)
│   │   ├── DataError.kt              # Remote / local error types
│   │   └── ErrorApp.kt               # Base error interface
│   └── presentation/ui/theme/        # Material 3 Color, Theme, and Typography
├── crypto/
│   ├── data/
│   │   ├── dto/                      # API response DTOs (TopListCoinDto, CryptoNewsDto)
│   │   ├── mapper/                   # DTO-to-domain mappers
│   │   ├── network/                  # CryptoRemoteDataSource & CryptoWebSocketDataSource
│   │   └── repository/               # CryptoRepositoryImpl
│   ├── domain/
│   │   ├── CryptoRepository.kt       # Repository abstraction
│   │   ├── model/                    # Domain models (CryptoCoin, CryptoNews, LiveCoinEvent)
│   │   └── use_case/                 # GetTopCryptocurrenciesUseCase, GetCryptoNewsUseCase, GetLiveCoinWebSocketUseCase
│   └── presentation/
│       ├── AppEvent.kt               # UI events
│       ├── list_coin/                # CoinListScreen, CoinListItem, CryptoViewModel, CryptoUiState
│       ├── live_coins/               # LiveCoinsScreen, LiveCoinItem, LiveCoinsViewModel
│       └── news/                     # NewsCoinsScreen, NewsCoinItem, CryptoNewsViewModel, CryptoNewsUiState
└── di/
    └── AppModule.kt                  # Hilt bindings & providers
```

---

## Getting Started

### Prerequisites

- **Android Studio** (Ladybug or newer recommended)
- **JDK 11** or higher
- **Android SDK 36** (Min SDK 26 / Android 8.0+)
- A **CryptoCompare API Key** (for REST & WebSocket streaming; get one at [CryptoCompare](https://min-api.cryptocompare.com/))

### Setup & Configuration

1. **Clone the repository**

   ```bash
   git clone https://github.com/IkkyKun10/Android-Crypto-News.git
   cd Android-Crypto-News
   ```

2. **Configure your API key**

   `app/build.gradle.kts` reads `WEB_CRYPTO_KEY` from `gradle.properties` and exposes it via `BuildConfig.CRYPTO_KEY`. Update `WEB_CRYPTO_KEY` in `gradle.properties` with your own CryptoCompare API key:

   ```properties
   WEB_CRYPTO_KEY="your_cryptocompare_api_key_here"
   ```

3. **Build and run**

   Open the project in Android Studio and run on an emulator/device, or build from the command line:

   ```bash
   ./gradlew assembleDebug
   ```

   To run unit tests:

   ```bash
   ./gradlew test
   ```

---

## License

This project is licensed under the **MIT License** — see the `LICENSE` file for details.
