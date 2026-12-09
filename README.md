<p align="center">
  <img src="Aitia%20Logo.png" alt="Aitia Logo" width="140" height="140" />
</p>

<h1 align="center">AITIA (Αἰτία)</h1>
<p align="center">
  <strong>Native Android Developer Bug &amp; Debugging Notebook</strong>
</p>
<p align="center">
  <em>Capture · Investigate · Resolve</em>
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Kotlin-2.0.21-7F52FF?logo=kotlin&logoColor=white" alt="Kotlin 2.0.21" />
  <img src="https://img.shields.io/badge/Jetpack%20Compose-Material%203-4285F4?logo=jetpackcompose&logoColor=white" alt="Jetpack Compose" />
  <img src="https://img.shields.io/badge/Min%20SDK-26%20(Android%208.0)-3DDC84?logo=android&logoColor=white" alt="Min SDK 26" />
  <img src="https://img.shields.io/badge/Target%20SDK-35-00F0FF" alt="Target SDK 35" />
  <img src="https://img.shields.io/badge/Architecture-Clean%20MVVM%20%2B%20Hilt-58A6FF" alt="Clean Architecture" />
</p>

<p align="center">
  <img src="docs/aitia-demo.gif" alt="AITIA Product Showcase" width="840" />
</p>

---

**Aitia (Αἰτία — Greek for "Cause" or "Reason")** is a precision-engineered, local-first Android application built for software developers and QA engineers. Keep all your bugs, stack traces, camera markups, device vitals, root-cause investigations, and resolution verifications in one OLED dark-mode mobile workbench—without losing context between phone and workstation.

---

## 📦 Download Release APK

You can install the pre-built release package directly on Android (Android 8.0+ / API 26+):

- **Direct APK:** [`releases/Aitia-v1.0.0-release.apk`](releases/Aitia-v1.0.0-release.apk)

```bash
# Install over ADB
adb install -r releases/Aitia-v1.0.0-release.apk
```

> **Signing note:** The included `Aitia-v1.0.0-release.apk` is assembled from the Gradle `release` variant (`BuildConfig.DEBUG = false`) and signed locally with a standard Android test certificate so it can be sideloaded directly. For Play Store distribution, configure your own `signingConfig` in `app/build.gradle.kts`.

---

## 🏛️ Product Architecture & Core Loop

```
┌─────────────────────────────────────────────────────────────┐
│                       AITIA CORE LOOP                       │
│                                                             │
│   Capture ──► Investigate ──► Fix ──► Verify ──► Learn      │
└─────────────────────────────────────────────────────────────┘
```

1. **Notice a defect** during on-device QA testing.
2. **Open Aitia** (or launch via Glance Widget / Shake-to-Report) and capture it in **under 30 seconds**.
3. **Continue testing** while Smart Auto-Triage and Duplicate Detection keep your queue clean.
4. **Return anytime** to analyze OCR-scanned logs, annotate screenshots, trace the root cause (Αἰτία), verify resolution, and export a PR or OLED QR ticket card.

---

## ✨ Implemented Features

### ⚡ 1. Sub-30-Second Quick Capture & Smart Triage
- Auto-focused title input with instant draft persistence in Jetpack DataStore.
- **Smart Auto-Triage (`SmartAutoTriageEngine`)**: Infers defect type, priority, relevant `#tags`, and initial reproduction steps as you type.
- **Duplicate Bug Detection (`DuplicateDetectionEngine`)**: Token & n-gram similarity matching surfaces potential duplicate reports before saving.
- Fast Type, Priority, Project, Environment pills, inline tag chips, and instant camera/OCR launch shortcuts.

### 🛠️ 2. The 13-Tool Magic Toolkit
Accessible from any Issue Detail screen (`MagicToolkitBottomSheet`):
- **🤖 Local AI Debug Assistant**: Uses Google Gemini (`gemini-1.5-flash`) with an encrypted API key for root-cause analysis and Kotlin code fixes—and automatically falls back offline to `AitiaDiagnostician` heuristics.
- **🐙 GitHub & GitLab PR Creator**: Generates Conventional Commit messages (`feat`, `fix`, etc.), branch names, PR titles, and full Markdown PR bodies in one tap—plus direct GitHub Issues API publishing via Retrofit.
- **📶 Wireless ADB Harvester**: Generates Android 11+ `adb pair` / `adb connect` Wi-Fi debugging & remote logcat commands using the local Wi-Fi IP.
- **📸 Snap & Draw on Screen (CameraX)**: Capture live device photos and annotate them with freehand ink, arrows, highlight boxes, and **privacy blur redaction** for API keys/PII.
- **🔍 Scan Terminal / Screen OCR (ML Kit)**: Point your camera at a workstation monitor or console log to extract exceptions, messages, file names, and line numbers straight into `StackTraceParser`.
- **🔀 Compare Design vs Reality**: Side-by-side split slider & alpha blend overlay to spot layout drift between mockups and device screenshots.
- **🎙️ Speak Steps (Hands-Free)** & **🎵 Record Audio Glitch**: Dictate numbered reproduction steps or record hardware speaker/audio glitches with live waveform visualization.
- **⚡ Snapshot Device Specs & Battery**: Captures RAM headroom, battery thermal state (°C), charging status, refresh rate (e.g., 60Hz/120Hz), and available storage.
- **📋 Grab Crash Logs (Auto)** & **🌐 Network / cURL Inspector**: Harvests local fatal logcat entries, formats raw JSON payloads, and generates ready-to-run `curl` commands.
- **🎟️ Share OLED Bug Card (1080×1350)**: Exports a dark-mode ticket image embedded with a ZXing QR code for Slack, Jira, or issue handoff.
- **🏷️ Scan Test Device Asset Tag**: ML Kit barcode/QR scanner to link physical QA hardware IDs and build tags.

### 🔍 3. Developer Workbench & Issue Detail
- **Status Lifecycle Stepper**: One-tap progression (`Open → Investigating → Blocked → Fixed → Verified → Closed`).
- **Expected vs Actual & Checklists**: Side-by-side contrast cards and interactive verification checklists with progress tracking.
- **Previous Fix Memory (`PreviousFixMatcher`)**: Surfaces past verified fixes for similar bugs.
- **Cross-Device Regression Verification Matrix**: Track pass/fail verification across target Android OS versions & hardware models.
- **Evidence Attachments**: Native Android Photo Picker, CameraX captures, and File Picker with async full-screen image/text preview.

### 🧪 4. Projects, Releases & Testing Sessions
- **Projects & Version Grouping**: Track defects by package name and release version (`Open`, `Fixed`, `Critical`).
- **Exploratory Testing Sessions**: Floating live session banner timer; issues logged during a session automatically link into that session report.
- **Environment Profiles**: Pre-configured and custom test hardware/OS profiles.

### 📊 5. Analytics, Trophies & Accelerometer Trigger
- **Diagnostic Insights (`InsightEngine`)**: Crash hotspots, defect category distributions, severity breakdowns, and verified resolution metrics.
- **Bug Slayer Profile (`AchievementEngine`)**: XP levels and unlockable trophies (*First Blood*, *Speed Demon*, *Radio Host*, and more).
- **Shake-to-Report**: Optional accelerometer listener in Settings to open Quick Capture immediately when testing a fullscreen build.

### 🔒 6. Privacy-First Security & Portability
- **SHA-256 PIN + Biometric App Lock**: Lifecycle-aware lock screen protects sensitive traces on launch and every background resume (strictly enforces numeric PINs and `BiometricPrompt` verification).
- **Encrypted Key Storage**: Gemini API key and GitHub Personal Access Token stored locally via Jetpack Security `EncryptedSharedPreferences`.
- **Backup & Export**: Full versioned JSON backup & restore via Android SAF, plus formatted Markdown & CSV exports.

### 🎨 7. Pure 0% OLED Themes & Glance Home Widget
- **4 Dedicated Pure `#000000` OLED Themes**:
  - **Obsidian Blue** (`#58A6FF` / `#38BDF8`)
  - **Cyberpunk Matrix** (`#00FF88` / `#00F0FF`)
  - **Nebula Amethyst** (`#BC8CFF` / `#F778BA`)
  - **Tokyo Monokai** (`#FF6188` / `#FC9867`)
- Plus **GitHub Dark Slate**, **Daylight Clean**, and **System Default** modes, paired with custom tactile haptics and a **Jetpack Glance Home Screen Widget** with live Open/Critical counters and 1-tap Quick Capture.

---

## 🛠️ Technology Stack

- **Language**: Kotlin `2.0.21`
- **UI Toolkit**: Jetpack Compose + Material 3 (`Compose BOM 2024.11.00`)
- **Architecture**: Clean Architecture + MVVM + Repository Pattern + Kotlin Coroutines / `StateFlow`
- **Dependency Injection**: Dagger Hilt `2.51.1` (`KSP 2.0.21-1.0.28`)
- **Local Persistence**: Room `2.6.1` + FTS5 full-text search
- **Camera, Vision & QR**: CameraX `1.4.1`, ML Kit Text Recognition `16.0.1`, ML Kit Barcode Scanning `17.3.0`, ZXing Core `3.5.3`
- **Networking & AI**: Retrofit `2.11.0`, OkHttp `4.12.0`, Kotlinx Serialization `1.7.3`, Google Generative AI SDK `0.9.0`
- **Security & Preferences**: DataStore Preferences `1.1.1`, AndroidX Biometric `1.2.0-alpha05`, Security Crypto `1.1.0-alpha06`
- **Navigation & Home Widget**: Navigation Compose `2.8.4`, AndroidX Glance AppWidget `1.1.1`
- **Testing**: JUnit `4.13.2`, MockK `1.13.9`, Turbine `1.0.0`, Coroutines Test `1.9.0`, Espresso `3.6.1`, Compose UI Test & Hilt Testing

---

## 🚀 Building & Running

### Prerequisites
- Android Studio Ladybug (`2024.2+`) or Android Gradle CLI
- JDK `21`
- Android SDK Platform `35` (`minSdk 26`, `targetSdk 35`)

### Build & Test Commands
```bash
# Clone the repository
git clone https://github.com/CodeSorcerer-007/Aitia.git
cd Aitia

# Run Unit Tests
./gradlew test

# Build Release APK
./gradlew assembleRelease

# Build & Install Debug APK on connected device
./gradlew installDebug
```

---

## 📄 License & Credits

Licensed under the **MIT License** — built with precision for the Android engineering community.

*Demo media music credit (video showcase): Sascha Ende, ende.app (CC BY 4.0).*
