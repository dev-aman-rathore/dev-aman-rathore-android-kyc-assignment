# Android KYC Assignment

A simple digital banking Android application that allows viewing customer lists, inspecting account details, resolving bank details via IFSC, and completing KYC verification by capturing a selfie image.

Demo Video Link : https://drive.google.com/file/d/1hEe99pZMsm_CR17yE-7qeq3sJ2oE8UBN/view?usp=sharing

## Project Information

* **Language:** Kotlin
* **UI Framework:** Jetpack Compose (Material 3)
* **Architecture:** Model-View-ViewModel (MVVM)
* **Dependency Injection:** Koin
* **Networking:** Retrofit
* **Local Database:** Room
* **Camera:** CameraX
* **Image Loading:** Coil

## Architecture

The project is structured following clean MVVM separation principles:

## Project Flow

### Accounts Screen
1. App fetches users list from the DummyJSON API.
2. App queries the Room database to check for existing local profiles.
3. If it is the first launch, the app initializes the customer entries in Room, assigning them a random IFSC code.
4. The repository merges remote network profiles with local database records (KYC state, selfie path, IFSC).
5. The screen displays the list separated into Verified and Pending tabs, with a functional search filter.

### Account Details
1. Displays the personal details and balance.
2. Performs an API call using the Razorpay IFSC API to fetch the bank branch details.
3. If the user's KYC status is pending, a "Do KYC" button is displayed. If verified, a verified badge and the captured selfie are rendered.

### KYC Flow
1. Clicking "Do KYC" launches the CameraX capture screen.
2. Prompts the user for camera permission if not already granted.
3. Displays a front-facing camera preview.
4. Tapping the shutter button captures a photo and saves it as a local file.
5. Saves the file path and marks `isKycVerified = true` in the Room Database.
6. Navigates back, and the UI dynamically refreshes to show the verified status.

## Folder Structure

```text
app/src/main/java/com/example/androidkycapp/
├── data/
│   ├── local/          # Room entities, DAO, and Database
│   ├── network/        # API interfaces and response DTO models
│   └── UserRepo.kt     # Repository coordinating local and remote data
├── domain/
│   └── Customer.kt     # Consolidated Domain UI model representing a customer
├── di/
│   ├── AppModule.kt    # Koin dependency injection configuration
│   └── BaseApplication.kt # Application class initializing Koin
└── ui/
    ├── screen/         # Compose UI screens and Navigation graph
    ├── theme/          # Theme color configurations
    └── viewmodel/      # ViewModels handling business state
```

## Future Improvements

Given more time or production scale requirements, the following improvements would be considered:
* **Enhanced Error Handling:** Introduce network connectivity listeners, offline fallback modes, and more user-friendly dialogs for API failures.


## Notes

The primary objective of this project was to implement a robust and consistent MVVM codebase meeting the assignment specifications while maintaining simple, cleaner fresher-level patterns and avoiding over-engineering.
