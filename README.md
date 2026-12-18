# EventCrafter

An Android game library and event log for people leading group activities. The idea came from a request to lead 90 minutes of games. Remembering which activities had worked for a particular group was harder than running them.

[Open the interactive Penpot prototype at Home](https://design.penpot.app/?screen=viewer&file-id=d8b5dc91-8a10-80c6-8009-1b3da76e66b0&page-id=d8b5dc91-8a10-80c6-8009-1b3da76e66b1&section=interactions&index=43&share-id=143eb678-93eb-4c97-9f00-90773b38b652) · [Reviewed application revision](https://github.com/JackWilliamDonaghy-Dev/EventCrafter_MobileAppDev_Project/commit/c5ac39729571bad9967f8fe569bdad916c3c2a5e)

## Run locally

1. Clone this repository and open its root folder in Android Studio.
2. Install Android SDK Platform 37 and use Android Studio’s bundled Gradle JDK with the project wrapper. Let Gradle sync and download dependencies.
3. Select the app configuration and a physical device or emulator running Android 7.0 (API 24) or later.
4. Press Run. A fresh installation starts with empty lists. No login or server is required.

For a debug build from the repository root, run `./gradlew :app:assembleDebug` on macOS/Linux or `.\gradlew.bat :app:assembleDebug` in Windows PowerShell. A terminal build needs a compatible JDK available through JAVA_HOME or PATH.

## Try the main flows

- **Game Library** — Choose ToGameLibrary and then ToAddEditGame. Enter a name, optional instructions and a positive whole number of minutes. Save. Tap a card to edit or delete the stored game. The library orders games by name.
- **Event Setup** — Choose ToEventSetup. Enter an event name and duration. The reflection can be left blank until after the event. Saving returns to the previous screen.
- **View Events** — Choose ToViewEvents and tap a saved event. Add a reflection about participation or what to repeat. The list sorts by the stored creation timestamp, newest first.

Android Back leaves the form without saving. Delete acts immediately, so use disposable entries for testing.

## Quick manual check

Create a test game at 15 minutes. Change it to 25 and check that the count stays the same. Close and reopen the app, confirm the changed value, then delete the test record. Repeat with an event and check that its reflection reopens. Check that blank names and zero minutes disable Save.

## Project guide

Source files live under [com.example.eventcrafter](app/src/main/java/com/example/eventcrafter).

- **EventCrafterApp.kt** defines the Navigation Compose routes. A route with an integer ID loads an existing record.
- **ui/screens** contains the Material 3 forms and scrollable lists. Event setup and event editing share a form.
- **ui/viewmodels** holds list StateFlows and observable form state. SavedStateHandle provides the selected ID.
- **ui/AppViewModelProvider.kt** constructs ViewModels with the repository from the application container.
- **data** contains the Room entities, DAO, database and offline repository. Kotlin coroutines handle writes. Room query flows refresh the lists.

## Scope and limitations

Games and events are managed independently. The EventGame junction entity exists, but selecting games for events, ordering them, calculating totals and recording per-game reflections are unfinished. Event dates are assigned automatically. The prototype also shows features beyond the build, including setup photos. CameraX, live sensors and scheduled WorkManager tasks are incomplete. Manual checks do not establish automated test coverage.

## Credits

Jack Donaghy · Mobile Applications · ATU Sligo

Learning references include Google’s [Inventory](https://github.com/google-developer-training/basic-android-kotlin-compose-training-inventory-app) and [Cupcake](https://github.com/google-developer-training/basic-android-kotlin-compose-training-cupcake) Android labs. AI assistance was used for troubleshooting, learning and documentation.
