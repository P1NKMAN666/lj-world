# LJ's WORLD
An original purple, pink and charcoal offline educational sandbox for landscape Android tablets. No accounts, ads, purchases, analytics or internet permissions. All items are unlocked.

## Play
Open app/src/main/assets/index.html in Chromium/Chrome to preview the self-contained HTML game. Data is saved locally; avoid clearing browser/app data if you want to keep creations. The APK will store progress separately from the browser demo.

## Build APK
Push the contents of this directory, including .github/workflows/android.yml, to a new GitHub repository on the main branch. The Build Android APK action will compile the app and attach LJ-World.apk to release v1.0. The direct link will be https://github.com/OWNER/REPOSITORY/releases/download/v1.0/LJ-World.apk after successful release. For private repos sign in first.

Alternatively with JDK 17, Gradle 8.9, and Android SDK 35 installed: gradle assembleDebug. Output is app/build/outputs/apk/debug/app-debug.apk. This debug APK is suitable for private testing; release signing with a persistent key is necessary for reliable future upgrades.

## Features
Isometric city and rooms, drawing and coloring outlines, seven Grade 1 practice areas, custom avatar, pet care, pretend nurse, farm, beginner coding paths, café orders, memory, number puzzles, optional daily missions, weather/time/season themes, gallery and parent learning progress. All visual assets and music sequence are original or standard emoji. Avatar is customizable, not an exact portrait. Gallery retains up to 24 images; export favorites. No data is sent anywhere.
