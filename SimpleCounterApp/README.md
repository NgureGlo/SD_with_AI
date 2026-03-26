# 📱 SimpleCounterApp

![Banner](https://images.unsplash.com/photo-1512941937669-90a1b58e7e9c?w=900&h=300&fit=crop&crop=center)

> A beginner-friendly Android counter app built with **Kotlin** and **Jetpack Compose** — demonstrating state management, declarative UI, and Material 3 design in under 100 lines of code.

Created as part of the *Prompt-Powered Kickstart* capstone project on AI-assisted learning.

[![Kotlin](https://img.shields.io/badge/Kotlin-2.0.0-7F52FF?logo=kotlin&logoColor=white)](https://kotlinlang.org/)
[![API](https://img.shields.io/badge/Min%20SDK-API%2024-brightgreen)](https://developer.android.com/about/versions/nougat)
[![Jetpack Compose](https://img.shields.io/badge/Jetpack%20Compose-2024.11-4285F4?logo=android)](https://developer.android.com/jetpack/compose)
[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](https://opensource.org/licenses/MIT)

---

## 📋 Table of Contents

- [Project Description](#-project-description)
- [Installation Instructions](#-installation-instructions)
- [Basic Usage Examples](#-basic-usage-examples)
- [Features Overview](#-features-overview)
- [Configuration Options](#-configuration-options)
- [Troubleshooting](#-troubleshooting)
- [Contributing Guidelines](#-contributing-guidelines)
- [License](#-license)
- [Learning Resources](#-learning-resources)

---

## 📖 Project Description

**SimpleCounterApp** is a minimal Android application that teaches the fundamentals of modern Android development using Kotlin and Jetpack Compose. It is intentionally small in scope so beginners can focus on understanding the underlying concepts rather than getting lost in complexity.

### What it demonstrates

- **State management** using `remember` and `mutableStateOf` — the foundation of every Compose app
- **Declarative UI** with Jetpack Compose, where the interface is a pure function of state
- **Material 3 theming** including automatic dark/light mode and dynamic color on Android 12+

### Project structure

```
SimpleCounterApp/
├── app/
│   └── src/
│       └── main/
│           ├── java/com/example/simplecounterapp/
│           │   ├── MainActivity.kt           ← App entry point + Counter UI
│           │   └── ui/theme/
│           │       ├── Theme.kt              ← Material 3 color scheme
│           │       └── Type.kt               ← Typography styles
│           ├── AndroidManifest.xml           ← App permissions & activity config
│           └── res/values/strings.xml        ← String resources
├── gradle/
│   ├── libs.versions.toml                   ← Dependency version catalog
│   └── wrapper/gradle-wrapper.properties    ← Gradle version config
├── app/build.gradle.kts                     ← App-level build config
├── build.gradle.kts                         ← Root build config
├── settings.gradle.kts                      ← Project settings
└── README.md
```

---

## 🚀 Installation Instructions

### Prerequisites

Ensure the following are installed before proceeding:

| Tool | Version | Notes |
|---|---|---|
| Android Studio | Hedgehog (2023.1.1) or newer | [Download here](https://developer.android.com/studio) |
| Kotlin | 2.0.0 | Bundled with Android Studio |
| Android Gradle Plugin | 8.7.3 | Managed via `libs.versions.toml` |
| Minimum SDK | API 24 (Android 7.0) | Covers ~96% of active devices |
| Target SDK | API 35 (Android 15) | Latest stable |
| JDK | 11+ | Bundled with Android Studio — no separate install needed |

---

### Option 1 — Android Studio (Recommended)

```bash
# Step 1: Clone the repository
git clone https://github.com/YOUR_USERNAME/SimpleCounterApp.git

# Step 2: Open Android Studio
# Go to File → Open → select the SimpleCounterApp folder

# Step 3: Wait for Gradle sync to complete
# This may take 2–5 minutes on first run as dependencies are downloaded

# Step 4: Create or select an emulator
# Go to Tools → Device Manager → Create Device
# Recommended: Pixel 6, API 33 (Tiramisu)

# Step 5: Run the app
# Click the ▶ Run button in the toolbar, or press Shift + F10
```

---

### Option 2 — Command Line

Requires Android SDK and an AVD (emulator) already configured.

```bash
# Navigate into the project folder
cd SimpleCounterApp

# (macOS/Linux) Make the Gradle wrapper executable
chmod +x ./gradlew

# Build a debug APK
./gradlew assembleDebug

# Install directly onto a connected device or running emulator
./gradlew installDebug
```

> 💡 **Physical device?** Enable USB Debugging on your phone via `Settings → Developer Options → USB Debugging`, then connect via USB before running `installDebug`.

---

## 🖥️ Basic Usage Examples

Once the app is running, the screen displays a centered counter with three controls:

```
┌──────────────────────────────┐
│                              │
│        Simple Counter        │
│                              │
│              0               │
│        Start pressing +!     │
│                              │
│        [ − ]      [ + ]      │
│                              │
│           [ Reset ]          │
│                              │
└──────────────────────────────┘
```

| Action | Result |
|---|---|
| Tap **+** | Counter increments by 1 |
| Tap **−** | Counter decrements by 1 (stops at 0) |
| Tap **Reset** | Counter returns to 0 |

### Key concepts in the code

**State management** — The counter value is held in observable state. Compose automatically re-renders only the parts of the UI that depend on it when it changes:

```kotlin
// 'remember' keeps the value alive across recompositions
// 'mutableStateOf' makes it observable — UI updates when count changes
var count by remember { mutableStateOf(0) }
```

**Declarative UI** — The interface is described as a function of state, not a sequence of imperative commands. No manual `setText()` calls required:

```kotlin
@Composable
fun CounterScreen() {
    var count by remember { mutableStateOf(0) }
    Column {
        Text("$count")                          // Re-renders automatically
        Button(onClick = { count++ }) { Text("+") }
    }
}
```

---

## ✨ Features Overview

| Feature | Details |
|---|---|
| ➕ **Increment** | Tap the `+` button to increase the count by 1 |
| ➖ **Decrement** | Tap the `−` button to decrease — cannot go below 0 |
| 🔄 **Reset** | Returns counter to 0 with a single tap |
| 🌙 **Dark / Light Mode** | Automatically follows system theme via Material 3 |
| 📱 **Dynamic Color** | On Android 12+, adapts color palette to your wallpaper |
| 💬 **Contextual Label** | Subtitle changes from "Start pressing +!" to "taps" once counting begins |
| ⚡ **Zero dependencies** | No third-party libraries — only Jetpack + Material 3 |
| 🔌 **Offline** | No network access required |

---

## ⚙️ Configuration Options

The app's behavior and appearance can be customized by editing the following files directly.

### Change the starting count value

In `MainActivity.kt`, find the state declaration and update the initial value:

```kotlin
// Default starts at 0
var count by remember { mutableStateOf(0) }

// Example: start at 10
var count by remember { mutableStateOf(10) }
```

### Change the minimum counter value

By default the counter cannot go below `0`. To allow negative numbers, update the decrement button's `onClick`:

```kotlin
// Current — stops at 0
Button(onClick = { if (count > 0) count-- })

// Allow negatives — remove the guard entirely
Button(onClick = { count-- })

// Custom floor — e.g., stop at -10
Button(onClick = { if (count > -10) count-- })
```

### Change the color scheme

Open `ui/theme/Theme.kt` and update the color values in `LightColorScheme` or `DarkColorScheme`:

```kotlin
private val LightColorScheme = lightColorScheme(
    primary = Color(0xFF1976D2),    // Change to any hex color
    secondary = Color(0xFF3949AB),
    ...
)
```

### Disable dynamic color (Android 12+)

In `ui/theme/Theme.kt`, set `dynamicColor = false` as the default:

```kotlin
@Composable
fun SimpleCounterAppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,   // ← Change from true to false
    ...
)
```

This forces the app to always use your custom palette instead of the device wallpaper colors.

### Change minimum SDK target

In `app/build.gradle.kts`:

```kotlin
defaultConfig {
    minSdk = 24    // Lower to support older devices, e.g. 21 for Android 5.0
    targetSdk = 35
}
```

---

## 🐛 Troubleshooting

### Gradle sync fails — plugin version mismatch

**Error:**
```
Failed to notify project evaluation listener.
Could not resolve com.android.tools.build:gradle:8.x.x
```
**Fix:** Open `gradle/libs.versions.toml` and ensure the `agp` version matches your Android Studio version:
```toml
[versions]
agp = "8.7.3"
kotlin = "2.0.0"
```
Then click **Sync Now** in the banner that appears in Android Studio.

---

### Emulator won't start — virtualization error

**Error:**
```
/dev/kvm is not found. HAXM is required to run this AVD.
```
**Fix (Windows):** Open *Control Panel → Programs → Turn Windows features on/off* and enable **Windows Hypervisor Platform**, then restart your PC.

**Fix (Linux):**
```bash
sudo apt install qemu-kvm
sudo adduser $USER kvm
# Log out and back in for the group change to take effect
```

---

### "Unresolved reference: setContent"

**Cause:** The `activity-compose` dependency is missing.

**Fix:** Confirm this line exists in `app/build.gradle.kts`:
```kotlin
implementation(libs.androidx.activity.compose)
```
Then sync Gradle.

---

### UI not updating when button is tapped

**Cause:** State was declared without `remember` or `mutableStateOf`.

```kotlin
// ❌ Wrong — UI will never recompose
var count = 0

// ✅ Correct
var count by remember { mutableStateOf(0) }
```

---

### Build succeeds but app crashes immediately on launch

**Cause:** Usually a missing `@Composable` annotation or calling a composable outside a composable context.

**Fix:** Ensure `CounterScreen()` is only ever called inside `setContent { }` or another `@Composable` function, and that it carries the `@Composable` annotation:

```kotlin
@Composable  // ← Must be present
fun CounterScreen(modifier: Modifier = Modifier) { ... }
```

---

## 🤝 Contributing Guidelines

Contributions are welcome, especially from other learners! Here's how to get involved:

### Reporting bugs

1. Check the [Troubleshooting](#-troubleshooting) section first.
2. Search existing [Issues](https://github.com/YOUR_USERNAME/SimpleCounterApp/issues) to avoid duplicates.
3. Open a new issue with:
   - A clear title and description
   - Steps to reproduce
   - Your Android Studio version and device/emulator API level
   - The full error message or stack trace if applicable

### Submitting a pull request

```bash
# 1. Fork the repository on GitHub

# 2. Clone your fork
git clone https://github.com/YOUR_FORK/SimpleCounterApp.git

# 3. Create a feature branch
git checkout -b feature/your-feature-name

# 4. Make your changes and commit
git add .
git commit -m "feat: add step size configuration option"

# 5. Push and open a PR
git push origin feature/your-feature-name
```

### Contribution ideas for beginners

- Add a **step size** setting (count by 2s, 5s, 10s)
- Add **haptic feedback** on button press
- Add an **undo** button using a history stack
- Persist the count across app restarts using **DataStore**
- Write **UI tests** using Compose testing APIs

### Code style

- Follow [Kotlin coding conventions](https://kotlinlang.org/docs/coding-conventions.html)
- Keep composables small and single-purpose
- Add comments explaining *why*, not just *what*

---

## 📄 License

This project is licensed under the **MIT License** — you are free to use, copy, modify, and distribute it for any purpose, including commercially, with no restrictions other than retaining the license notice.

```
MIT License

Copyright (c) 2024 SimpleCounterApp Contributors

Permission is hereby granted, free of charge, to any person obtaining a copy
of this software and associated documentation files (the "Software"), to deal
in the Software without restriction, including without limitation the rights
to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
copies of the Software, and to permit persons to whom the Software is
furnished to do so, subject to the following conditions:

The above copyright notice and this permission notice shall be included in all
copies or substantial portions of the Software.

THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT.
```

---

## 📚 Learning Resources

| Resource | Type | Link |
|---|---|---|
| Kotlin Official Docs | Documentation | [kotlinlang.org](https://kotlinlang.org/docs/home.html) |
| Jetpack Compose Basics | Documentation | [developer.android.com](https://developer.android.com/jetpack/compose/documentation) |
| State in Compose | Guide | [developer.android.com/compose/state](https://developer.android.com/jetpack/compose/state) |
| Compose Basics Codelab | Hands-on | [g.co/codelabs/compose-basics](https://developer.android.com/codelabs/jetpack-compose-basics) |
| Android Kotlin Fundamentals | Course | [developer.android.com](https://developer.android.com/courses/android-basics-kotlin/course) |
| Jetpack Compose Crash Course | Video | [YouTube — Philipp Lackner](https://www.youtube.com/watch?v=6_wK_Ud8--0) |
| Android Dev for Beginners | Video | [YouTube — freeCodeCamp](https://www.youtube.com/watch?v=FjrKMcnKahY) |

---

*Built with ❤️ using Kotlin, Jetpack Compose, and AI-assisted learning.*
