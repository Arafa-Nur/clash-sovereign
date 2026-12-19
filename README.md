# Clash Sovereign Widget

Native Android home-screen widget APK for **Clash Sovereign** — track your Clash of Clans upgrade and builder timers directly from your home screen.

Web app: https://clash-sovereign.netlify.app/

## Features
- Native Android app with the **Clash Sovereign Timeline** home-screen widget
- Paste your Clash of Clans **Data Export JSON** to load live upgrade timers
- Automated debug APK builds via **GitHub Actions**

## Download & Install
1. Open the [Releases](https://github.com/Arafa-Nur/clash-sovereign/releases/latest) page.
2. Download the `.apk` file under **Assets**.
3. Install it on your Android phone (allow **Install unknown apps** if prompted).

## How to Use
1. Copy your **Data Export JSON** from Clash of Clans.
2. Open **Clash Sovereign** and tap **Paste**.
3. Add the **Clash Sovereign Timeline** widget to your home screen.

## Project Structure
- `.github/workflows/` — GitHub Actions workflow that builds the APK
- `app/` — Android app source code, widget provider, and XML layouts
- `build.gradle.kts`, `gradle.properties`, `settings.gradle.kts` — Gradle configuration
