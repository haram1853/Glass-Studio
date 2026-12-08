# Glass Studio

Android app with a Liquid Glass-inspired widget collection for Samsung and other Android launchers.

## First version
- Compose-based widget gallery and setup guide
- Real home-screen clock, battery and calendar widgets (Jetpack Glance)
- Glass-inspired dark UI
- GitHub Actions workflow to build a debug APK

Weather and music cards are currently visual previews; live weather requires a provider/API and music controls need a media-session integration.

## Build
Open this project in Android Studio (Hedgehog or newer), allow Gradle sync, then run the `:app` configuration.

Or download the APK from the **Actions → Android Debug APK** workflow artifact after a successful run.

Minimum Android version: Android 8.0 (API 26).
