# RetailBankDemoApp

## Project Overview

RetailBankDemoApp is a native Android retail banking demonstration application built using Kotlin, Clean Architecture, MVVM, and Unidirectional Data Flow (UDF).

The application demonstrates modern Android development practices, including user authentication, account management, session handling, API integration, and lifecycle-aware UI state management.

The project follows a feature-based package structure within a single Gradle module (`:app`), with clear separation of presentation, domain, and data responsibilities.

## Architecture

The application follows **Clean Architecture with MVVM and Unidirectional Data Flow (UDF)**.

### Package Structure

```text
com.example.retailbankdemoapp/
├── core/
│   ├── common/
│   ├── di/
│   ├── domain/
│   └── network/
├── features/
│   ├── auth/
│   ├── home/
│   ├── cards/
│   ├── payments/
│   ├── profile/
│   └── session/
└── BaseApp.kt
```

### Architecture Layers

| Layer | Responsibilities |
|---|---|
| Presentation | Activities, Fragments, ViewModels, ViewBinding, UI state, and UI events |
| Domain | Business models, Use Cases, and repository interfaces |
| Data | Repository implementations, API services, data mappers, and DataStore session management |

### Key Features

- **Authentication:** Login screen with input validation, loading indicators, and error handling.
- **Session Management:** Persistent login state and automatic session restoration.
- **Home:** Customer information and bank account listing.
- **Account Details:** Displays selected account information using a shared NavGraph-scoped ViewModel.
- **Profile:** Displays user information and provides logout functionality.
- **Network Handling:** Centralized API error handling and network connectivity monitoring.
- **Cards:** Placeholder screen for future card management enhancements.
- **Payments:** Placeholder screen for future payment functionality.

### Technical Highlights

- Clean Architecture with separation of concerns.
- MVVM with Unidirectional Data Flow (UDF).
- StateFlow for observing UI state.
- SharedFlow for one-time UI events.
- Hilt for dependency injection.
- Retrofit and OkHttp for REST API integration.
- Gson for JSON serialization and deserialization.
- Preferences DataStore for persistent session management.
- In-memory repository caching to reduce unnecessary API calls.
- Lifecycle-aware Flow collection.
- AndroidX Navigation for Fragment navigation.
- Android SplashScreen API with session restoration.
- ViewBinding for type-safe view access.

## Technology Stack

| Category | Technologies |
|---|---|
| Language | Kotlin 2.x |
| UI | XML, ViewBinding, Material Components |
| Architecture | Clean Architecture, MVVM, Unidirectional Data Flow (UDF) |
| Navigation | Jetpack Navigation |
| Dependency Injection | Hilt |
| Networking | Retrofit, OkHttp, Gson |
| Asynchronous Programming | Kotlin Coroutines, Flow, StateFlow |
| Local Storage | Preferences DataStore |
| Lifecycle | AndroidX Lifecycle |
| Build Tools | Android Gradle Plugin (AGP), KSP, Gradle Version Catalog |

## Build & Run

### Prerequisites

- Android Studio (compatible with the project's Gradle and Android Gradle Plugin versions).
- JDK 17.
- Android SDK 37.
- Internet connection for dependency resolution.

### Clone the Repository

```bash
git clone https://github.com/Ashok-506/RetailBankDemoApp.git
```

Navigate to the project directory:

```bash
cd RetailBankDemoApp
```

### Build the Application

Using Gradle Wrapper:

```bash
./gradlew assembleDebug
```

On Windows:

```bash
gradlew.bat assembleDebug
```

### Install on a Connected Device

```bash
./gradlew installDebug
```

On Windows:

```bash
gradlew.bat installDebug
```

### Launch the Application

Open the project in Android Studio, allow Gradle synchronization to complete, and run the `app` configuration on an emulator or connected Android device.

## Technical Decisions

- **Clean Architecture:** Separates business logic from Android framework and data implementation details.
- **MVVM + UDF:** Keeps UI state predictable and separates UI rendering from business logic.
- **StateFlow and SharedFlow:** Distinguishes continuously observable UI state from one-time UI events.
- **Hilt:** Provides centralized and maintainable dependency management.
- **Jetpack Navigation:** Simplifies navigation between application features and supports shared ViewModel scopes.
- **DataStore:** Provides asynchronous persistent storage for session information.
- **Repository Pattern:** Separates data sources from domain-level business logic.
- **In-memory Caching:** Avoids unnecessary repeated data retrieval during the application session.

## Known Limitations

- Authentication currently uses a mock repository instead of a production authentication backend.
- Cards and Payments features are placeholder implementations.
- Session information uses standard Preferences DataStore. Production banking applications should implement appropriate secure token storage, preferably using Android Keystore-backed encryption.
- The application currently uses a single Gradle module (`:app`). It can be migrated to a multi-module architecture as the project grows.
- API integration and backend-dependent functionality are limited by the availability of the demonstration backend.

## Future Enhancements

- Integrate a production authentication backend.
- Implement complete Cards and Payments functionality.
- Introduce secure token storage using Android Keystore.
- Add automated unit and UI tests.
- Implement offline-first account data management.
- Introduce multi-module Gradle architecture as the application expands.

## Test Credentials

Use the following demo credentials to log in to the application during assessment.
| Field | Value |
|---|---|
| Username | `testuser` |
| Password | `Password123` |

> **Note:** These credentials are intended exclusively for application assessment and demonstration purposes. They do not represent real banking accounts or customer information.  

## Author

**Android Developer**

Developed as a demonstration of modern native Android application architecture and development practices.
