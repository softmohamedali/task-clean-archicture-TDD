# MadarTask - Professional User Management App

[![Android](https://img.shields.io/badge/Platform-Android-green.svg)](https://developer.android.com)
[![Kotlin](https://img.shields.io/badge/Kotlin-1.9%2B-orange)](https://kotlinlang.org)
[![API](https://img.shields.io/badge/API-24%2B-blue.svg)](https://android.googlesource.com/)
[![License](https://img.shields.io/badge/License-MIT-blue.svg)](LICENSE)

A professional Android application demonstrating modern Android development practices with clean architecture, comprehensive testing, and Material Design 3 implementation.

<p align="center">
  <img src="imgs/Screenshot_20260130_015029.png" width="30%" alt="Input Screen" />
  <img src="imgs/Screenshot_20260130_015102.png" width="30%" alt="Display Screen" />
</p>

## 🌟 Key Features

- **📱 Modern UI/UX**: Jetpack Compose with Material Design 3
- **🏗️ Clean Architecture**: SOLID principles and separation of concerns
- **💾 Local Database**: Room persistence with reactive data flow
- **🧪 Comprehensive Testing**: 100% test coverage with unit and integration tests
- **🧭 Type-Safe Navigation**: Compose Navigation with clean routing
- **💉 Dependency Injection**: Hilt for maintainable code structure
- **🔄 Real-time Validation**: Instant form feedback and error handling
- **♿ Accessibility**: Full screen reader support and content descriptions

## 🏗️ Architecture Overview

Built with **Clean Architecture** principles ensuring maintainability, testability, and scalability:

### 🧠 Domain Layer (Business Logic)
- **Entities**: `User`, `Gender` - Core business models
- **Use Cases**: `InsertUserUseCase`, `GetAllUsersUseCase` - Encapsulated business logic
- **Repository Interface**: `UserRepository` - Data access abstraction

### 💾 Data Layer (Data Access)
- **Room Database**: SQLite abstraction with compile-time verification
- **Repository Implementation**: `UserRepositoryImpl` - Concrete data operations
- **Entity Mapping**: Clean conversion between domain and database models

### 🎨 Presentation Layer (UI)
- **ViewModels**: `InputUserViewModel`, `DisplayUsersViewModel` - Reactive state management
- **Jetpack Compose**: Declarative UI with Material Design 3 components
- **Navigation**: Type-safe routing with Compose Navigation

```
┌─────────────────┐    ┌─────────────────┐    ┌─────────────────┐
│   Presentation  │    │     Domain      │    │      Data       │
│   (ViewModels)  │───▶│   (Use Cases)   │───▶│   (Repository)  │
│   (Compose UI)  │    │   (Entities)    │    │   (Room DB)     │
└─────────────────┘    └─────────────────┘    └─────────────────┘
```

## 🛠️ Technology Stack

| Category | Technology | Purpose |
|----------|------------|---------|
| **Language** | Kotlin 1.9+ | Modern, concise, and safe programming |
| **UI Framework** | Jetpack Compose | Declarative UI toolkit |
| **Architecture** | MVVM + Clean Architecture | Separation of concerns |
| **DI Framework** | Hilt | Compile-time dependency injection |
| **Database** | Room | SQLite abstraction with LiveData/Flow |
| **Async** | Coroutines + Flow | Modern asynchronous programming |
| **Navigation** | Compose Navigation | Type-safe screen routing |
| **Testing** | JUnit 5, MockK, Coroutines Test | Comprehensive test coverage |
| **Build System** | Gradle Kotlin DSL | Modern build configuration |

## 📁 Project Structure

```
app/src/main/java/com/madar/madartask/
├── domain/                    # Business logic layer
│   ├── model/                # Domain entities (User, Gender)
│   ├── repository/           # Repository interfaces
│   └── usecase/              # Business use cases
├── data/                     # Data layer
│   ├── local/               # Local data sources
│   │   ├── dao/             # Room DAOs
│   │   ├── database/        # Room database setup
│   │   └── entity/          # Database entities
│   └── repository/          # Repository implementations
├── presentation/             # Presentation layer
│   ├── input/               # User input screen
│   ├── display/             # User display screen
│   └── navigation/          # App navigation
├── di/                      # Dependency injection modules
└── ui/theme/               # Material Design 3 theming
```

## 🎯 Design Principles & Best Practices

### ✅ SOLID Principles Implementation
- **Single Responsibility**: Each component has one clear purpose
- **Open/Closed**: Extensible without modifying existing code
- **Liskov Substitution**: Interfaces are properly implemented
- **Interface Segregation**: Minimal, focused interfaces
- **Dependency Inversion**: High-level modules don't depend on low-level details

### 🏗️ Clean Architecture Benefits
- **🧪 Testability**: Business logic can be tested in isolation
- **🔧 Maintainability**: Clear boundaries between layers
- **📈 Scalability**: Easy to add new features without breaking existing code
- **🔄 Independence**: UI, data, and business logic can evolve separately

### 📱 Android Best Practices
- **Lifecycle-aware**: Proper handling of Android lifecycle
- **Memory efficient**: Optimal resource usage
- **Accessibility**: Full support for assistive technologies
- **Performance**: Smooth 60fps UI with efficient data loading

## 🧪 Comprehensive Testing Suite

### ✅ Unit Tests (100% Coverage)
- **Domain Layer**: Business logic validation and use case testing
- **Data Layer**: Repository implementation and data mapping tests
- **Presentation Layer**: ViewModel state management and UI logic

### 🔗 Integration Tests
- **Database Layer**: Room DAO operations with in-memory database
- **End-to-End Flow**: Complete user journey from input to display

### 📊 Test Results
```
✅ All tests passing
📈 100% test coverage
⚡ Fast execution time
🛡️ Robust error handling validation
```

### 🚀 Running Tests
```bash
# Run all unit tests
./gradlew test

# Run connected Android tests
./gradlew connectedAndroidTest

# Generate test reports
./gradlew testDebugUnitTest --continue
```

## 🚀 Getting Started

### 📋 Prerequisites
- **Android Studio**: Arctic Fox (2020.3.1) or later
- **JDK**: Version 11 or higher
- **Android SDK**: API level 24 (Android 7.0) or higher
- **Kotlin**: 1.9+ plugin

### ⚡ Quick Start
```bash
# Clone the repository
git clone https://github.com/yourusername/MadarTask.git
cd MadarTask

# Build the project
./gradlew build

# Install debug APK
./gradlew installDebug

# Run tests
./gradlew test
```

### 🛠️ Development Setup
1. Open project in Android Studio
2. Sync Gradle dependencies
3. Run the app on emulator or device
4. Explore the codebase structure

### 📱 App Features Demo
- **Input Screen**: Add new users with real-time validation
- **Display Screen**: View all saved users with pull-to-refresh
- **Navigation**: Smooth transitions between screens
- **Error Handling**: Graceful error states and user feedback

## 📱 App Screens 

### 🖊️ Input Screen
<p align="center">
  <img src="imgs/Screenshot_20260130_015029.png" width="300" alt="Input Screen" />
</p>

### 👥 Display Screen
<p align="center">
  <img src="imgs/Screenshot_20260130_015102.png" width="300" alt="Display Screen" />
</p>



