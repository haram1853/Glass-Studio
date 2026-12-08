# Glass Studio

An Android widget collection with a Liquid Glass-inspired look, designed for Samsung One UI and other Android launchers.

## Included in v1
- **Glass Clock** — home-screen clock and date widget.
- **Glass Battery** — reads the current battery level.
- **Glass Calendar** — date, weekday and month widget.
- Compose-based app screen with widget previews and setup instructions.

## Install / use
1. Install the APK from the successful **Actions → Android Debug APK** workflow run.
2. Open Glass Studio once.
3. Long-press an empty area of the home screen.
4. Open **Widgets → Glass Studio**, then drag a widget onto the home screen.

## Build
The GitHub Actions workflow builds a debug APK on every push to `main` and when manually started from the Actions tab. It uses Java 17 and Gradle 8.9.

The APK artifact is named `Glass-Studio-debug`.

## Notes
These are real Android home-screen widgets built with Jetpack Glance. Android launchers control widget refresh timing and how transparency appears over the wallpaper. Live weather and interactive music controls are planned for later versions; those cards are not part of the current working widget set.
