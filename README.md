# Rick and Morty — Character Explorer

An Android application built with **Kotlin and Jetpack Compose** that allows users to explore, search, view, and save characters from the Rick and Morty universe.

The application uses the public [Rick and Morty API](https://rickandmortyapi.com/documentation) and demonstrates modern Android development concepts, including Retrofit, Paging 3, Room Database, Preferences DataStore, Koin Dependency Injection, Coil, Kotlin Coroutines, Flow, and Compose Destinations.

---

## 1. Project Overview

**Project Name: Rick and Morty — Character Explorer  
**Platform: Android  
**Language: Kotlin  
**UI Framework: Jetpack Compose  
**Architecture: MVVM with Repository Pattern  
**Minimum SDK: 24  
**Compile SDK: 36  
**API: Rick and Morty REST API

### Project Objective

The main objective of this project is to develop an Android application that allows users to browse and search Rick and Morty characters, view character information, and save favorite characters for offline access.

The project was developed as part of an Android practical examination to demonstrate the practical implementation of modern Android development libraries and architectural patterns.

---

## 2. Features

### 2.1 Character Browsing

- Fetches character information from the Rick and Morty public API.
- Displays character images, names, species, and status.
- Uses Jetpack Compose to build the user interface.
- Loads character images using Coil.

### 2.2 Infinite Scrolling

- Implements Paging 3 for paginated API data.
- Automatically loads additional characters when the user scrolls.
- Does not require a manual Next button.
- Uses a custom `CharacterPagingSource` to manage API pagination.

### 2.3 Search Functionality

- Allows users to search characters by name.
- Uses Kotlin Flow to observe search input.
- Implements a 400 ms debounce to reduce unnecessary API requests.
- Uses `flatMapLatest` to switch to the latest search query.

### 2.4 Character Status Filter

- Supports filtering characters by status:
  - All
  - Alive
  - Dead
  - Unknown
- Combines search queries and status filters when requesting data.
- Handles HTTP 404 responses as empty search results.

### 2.5 Character Details

- Provides a separate character details screen.
- Retrieves character information using the character ID.
- Uses Compose Destinations for navigation.

### 2.6 Favorites

- Allows users to add and remove favorite characters.
- Stores favorite characters in a local Room database.
- Displays saved favorites on a separate screen.
- Uses Room Flow to observe favorite data.

### 2.7 Settings

- Provides theme preferences:
  - Light
  - Dark
  - System Default
- Provides list/grid display preferences.
- Uses Preferences DataStore to persist user settings.

### 2.8 Offline Support

Offline browsing through Room caching is a planned enhancement and is not yet confirmed as implemented. Favorite characters are stored locally and remain available after restarting the application.


## 3. Technologies and Libraries

| Technology | Purpose 

| Kotlin | Main programming language 
| Jetpack Compose | Building the declarative Android UI 
| Retrofit | Making REST API requests 
| Gson Converter | Converting JSON responses into Kotlin objects 
| Kotlin Coroutines | Executing asynchronous operations 
| Kotlin Flow | Observing and reacting to data changes 
| Paging 3 | Implementing infinite scrolling 
| Room Database | Persisting favorite characters locally 
| Preferences DataStore | Saving theme and view preferences 
| Koin | Dependency injection 
| Coil | Loading character images 
| Compose Destinations | Managing screen navigation 

### 3.1 Retrofit

Retrofit is used to communicate with the Rick and Morty REST API.

It provides API endpoints for:

- Retrieving paginated characters.
- Searching characters by name.
- Filtering characters by status.
- Retrieving individual character details.

The API response is converted into Kotlin data classes using Gson.

### 3.2 Preferences DataStore

Preferences DataStore stores user preferences persistently.

The application uses it to save:

- Selected theme.
- Selected list/grid view type.

These preferences are observed using Kotlin Flow.

### 3.3 Koin Dependency Injection

Koin manages application dependencies.

It provides dependencies such as:

- Retrofit API service.
- Character repository.
- Room database.
- DAO.
- Preferences manager.
- ViewModels.

This reduces manual object creation and improves separation of responsibilities.

### 3.4 Coil

Coil is used to load character images from remote image URLs.

It integrates with Jetpack Compose and handles asynchronous image loading.

### 3.5 Room Database

Room provides local SQLite database functionality.

It is used to:

- Store favorite characters.
- Retrieve saved favorites.
- Remove characters from favorites.
- Observe favorite data through Flow.

### 3.6 Paging 3

Paging 3 manages large API datasets efficiently.

A custom `CharacterPagingSource` loads characters page by page and supports automatic loading during scrolling.

### 3.7 Kotlin Coroutines and Flow

Coroutines are used for asynchronous operations, including network requests and database operations.

Flow is used to observe changing data such as:

- Search queries.
- User preferences.
- Favorite characters.

The application also uses `debounce`, `combine`, `distinctUntilChanged`, and `flatMapLatest` for reactive data handling.

### 3.8 Compose Destinations

Compose Destinations is used to manage navigation between application screens.

It provides type-safe navigation through annotated destination composables.


## 4. Architecture

The project follows the **MVVM (Model-View-ViewModel)** architecture with the Repository Pattern.

### Architecture Layers

**Presentation Layer**
- Compose screens.
- UI components.
- ViewModels.
- UI state management.

**Data Layer**
- Repositories.
- Remote API service.
- Paging source.
- Room database.
- DataStore.
- Data mapping.

**Dependency Injection Layer**
- Koin module.
- Dependency providers.

### Data Flow

1. The UI requests data through a ViewModel.
2. The ViewModel communicates with the repository.
3. The repository retrieves data from the API or local database.
4. Retrofit handles remote API communication.
5. Room handles local persistence.
6. Flow and Paging deliver data to the UI.
7. Jetpack Compose updates the screen when the data changes.

## 5. Project Structure

The main application package is:

`com.sslwireless.rickandmorty`

```text
com.sslwireless.rickandmorty
│
├── data
│   ├── local
│   │   ├── dao
│   │   │   └── CharacterDao.kt
│   │   ├── entity
│   │   │   └── CharacterEntity.kt
│   │   └── CharacterDatabase.kt
│   │
│   ├── mapper
│   │   └── CharacterMapper.kt
│   │
│   ├── paging
│   │   └── CharacterPagingSource.kt
│   │
│   ├── preferences
│   │   └── PreferencesManager.kt
│   │
│   ├── remote
│   │   ├── CharacterApiService.kt
│   │   └── CharacterResponse.kt
│   │
│   └── repository
│       ├── CharacterRepository.kt
│       └── FavoriteRepository.kt
│
├── di
│   └── AppModule.kt
│
├── presentation
│   ├── components
│   │   └── CharacterImage.kt
│   │
│   ├── screens
│   │   ├── CharacterListScreen.kt
│   │   ├── CharacterDetailsScreen.kt
│   │   ├── FavoritesScreen.kt
│   │   └── SettingsScreen.kt
│   │
│   └── viewmodel
│       ├── CharacterViewModel.kt
│       ├── CharacterDetailsViewModel.kt
│       ├── FavoriteViewModel.kt
│       └── SettingsViewModel.kt
│
├── MainActivity.kt
└── RickAndMortyApplication.kt
```

*Note: The structure above describes the main architectural organization. Actual filenames and generated navigation files may differ slightly as development continues.*

---

## 6. API Information

**Base URL:**

`https://rickandmortyapi.com/api/`

**API Documentation:**

https://rickandmortyapi.com/documentation

### Endpoints Used

| Endpoint | Purpose |

| `GET /character` | Retrieve characters |
| `GET /character?page=2` | Retrieve a specific page |
| `GET /character?name=rick` | Search by character name |
| `GET /character?status=alive` | Filter by status |
| `GET /character/{id}` | Retrieve character details |

The API is publicly accessible and does not require an API key.

## 7. Git and Version Control

The project is maintained using Git and hosted on GitHub.

**Repository:**  
https://github.com/shamimmozumder/Rick-and-Morty

Git is used to track development progress and maintain a history of project changes.

Typical Git workflow:

```bash
git add .
git commit -m "feat: describe the completed feature"
git push origin main
```

The project is developed and committed in separate milestones to maintain a clear development history.

---

## 8. Build and Run Instructions

### Requirements

- Android Studio.
- JDK compatible with the project's Gradle configuration.
- Android SDK 36.
- Internet connection.
- Android device or emulator.

### Steps

1. Clone the repository:

```bash
git clone https://github.com/shamimmozumder/Rick-and-Morty.git
```

2. Open the project in Android Studio.

3. Wait for Gradle synchronization to finish.

4. Connect an Android device or start an emulator.

5. Click **Run** to build and launch the application.

---

## 9. Testing

The following areas should be tested before final submission:

- Character API loading.
- Infinite scrolling.
- Search by character name.
- Search with no matching results.
- Character status filtering.
- Character details navigation.
- Adding and removing favorites.
- Favorites persistence after restarting the application.
- Theme preference persistence.
- List/grid preference persistence.
- Loading and retry behavior during network failure.
- Offline browsing, once local character caching is implemented.

---

## 10. Known Gaps and Future Improvements

The following improvements remain planned or require final verification:

- Implement Room-based caching for offline character browsing.
- Verify all navigation flows and back-stack behavior.
- Verify loading, error, and retry states under poor network conditions.
- Add automated unit tests for ViewModels and repositories.
- Capture final application screenshots.
- Generate and test the debug APK.
- Complete final README verification against the submitted application.

---

## 11. Use of AI Assistance

AI tools were used as development assistance during the project.

They helped with:
- Understanding Android libraries and their implementation.
- Debugging compilation and configuration issues.
- Reviewing architecture and code organization.
- Explaining Kotlin and Jetpack Compose concepts.

The project code was integrated and worked on within Android Studio. The developer is responsible for understanding, testing, and validating the final implementation.

---

## 12. Conclusion

Rick and Morty — Character Explorer demonstrates the practical use of modern Android development technologies.

The project combines REST API integration, pagination, reactive programming, local data persistence, dependency injection, image loading, and declarative UI development.

It was designed to demonstrate a maintainable MVVM-based Android application while providing users with a simple way to explore and save their favorite Rick and Morty characters.
