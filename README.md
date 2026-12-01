# CareQueue

Offline Android app for managing a clinic patient queue using **Kotlin**, **Jetpack Compose (Material 3)**, **Room SQLite**, **MVVM**, and **Type-Safe Navigation Compose**.

---

## Requirements on a New System
- **Android Studio** (Ladybug or newer recommended)
- **Android SDK Platform 35** (`compileSdk = 35`, `minSdk = 24`)
- **Internet connection** for the first Gradle Sync (to download dependencies)
- An **Android Emulator (AVD)** or physical Android device (USB Debugging enabled)

---

## How to Clone & Run on a New PC
1. **Clone the repository:**
   ```bash
   git clone https://github.com/ArkQube/CareQueue.git
   ```
2. **Open in Android Studio:**
   - Launch Android Studio → **File → Open...**
   - Select the **`CareQueue`** folder directly (the folder containing `build.gradle.kts` and `settings.gradle.kts`).
3. **Gradle Sync:**
   - Wait for Gradle Sync to finish.
   - Android Studio automatically creates `local.properties` with your PC's Android SDK path (`sdk.dir=...`). No code changes are needed.
4. **Run the App:**
   - Select an emulator/device and click **Run (`▶`)**.
   - Or build the debug APK from terminal:
     ```bash
     # Windows
     .\gradlew.bat assembleDebug

     # macOS / Linux
     ./gradlew assembleDebug
     ```
   - Generated APK path: `app/build/outputs/apk/debug/app-debug.apk`

---

## Package Structure (`com.example.carequeue`)
- `data/` — `Patient.kt` (`@Entity` `patient_table`), `PatientDao.kt` (`@Dao`), `ClinicDatabase.kt` (`@Database` Singleton)
- `viewmodel/` — `PatientViewModel.kt` (`allPatients: StateFlow`, `addPatient`, `toggleStatus`, `deletePatient`)
- `navigation/` — `NavRoutes.kt` (`Queue`, `Register`, `PatientDetail`), `NavGraph.kt` (`Scaffold` + `NavigationBar` + `NavHost`)
- `screens/` — `QueueListScreen.kt`, `RegisterPatientScreen.kt`, `PatientDetailScreen.kt`
- `MainActivity.kt` — App entry point
