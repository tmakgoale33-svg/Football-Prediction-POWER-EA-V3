# Football Prediction POWER EA V1 — Android starter project

## Included
- Native Android app built with Kotlin + Jetpack Compose
- Demo match scanner with Strong / Medium / Wait labels
- 1X2 odds display, goals/BTTS/correct-score/corners estimates
- Paper-bet stake tracker and local in-memory history
- GitHub Actions workflow at `.github/workflows/android-apk.yml` to build a debug APK in the cloud

## Important limitations
This is a starter build, not a compiled APK. The fixtures and odds are illustrative demo data. Predictions are simple demonstration heuristics, not trained AI and not verified betting edges. The app does not connect to Betway or place real bets. Live fixtures, results, statistics and odds require a licensed football-data provider/API and an API key; bookmaker odds may require a separate permitted feed.

## Build the APK from an Android phone using GitHub Actions
1. Extract this ZIP on your phone.
2. In a browser, create a new **public or private** GitHub repository named `Football-Prediction-POWER-EA-V1`.
3. Upload the extracted project files and folders to the repository root, preserving folder structure (especially `.github/workflows/android-apk.yml`). If the mobile upload page cannot upload folders, use GitHub's browser desktop-site mode or a Git client app that supports adding folders.
4. Open the repository's **Actions** tab. Enable Actions if prompted.
5. Select **Build Android APK**, then **Run workflow** (or push to `main` to trigger it automatically).
6. Wait for the workflow to finish successfully. Open the completed run and download the artifact named `Football-Prediction-POWER-EA-V1-debug-apk`.
7. Extract the downloaded artifact ZIP. Tap `app-debug.apk` and allow installation from that source if Android asks. Only install builds from your own repository.

The workflow uses a hosted Linux runner, Java 17, Gradle 8.9 and Android SDK 35. The APK is a debug/test build. A production release should be signed with a private keystore that you keep safe and never share in chat.
