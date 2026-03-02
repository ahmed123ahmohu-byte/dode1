# Goblin (جوبلن) — Offline AI Android Agent

Goblin is a fully-offline Android AI assistant built with **Kotlin + Jetpack Compose + MVVM + Clean Architecture mindset**.
No paid or cloud AI API is used.

## ✨ Features
- Conversational personality (friend-like, social, humorous).
- Local context engine + rule-based brain (extensible to local LLM later).
- Supports multiple domains (tech, politics, philosophy, media discussions).
- Programming expert mode for code/debug guidance.
- Political analyst mode.
- Friend mode.
- Mood system (changes response style based on user sentiment).
- Local memory snippets.
- Chat history persistence (DataStore).
- Material 3 UI + dark mode.
- Splash screen animation.
- Settings screen to switch Goblin mode.
- Fully offline execution.

## 🏗️ Architecture
App package structure:
- `core/`: App container and root wiring.
- `ai_engine/`: Context builder, sentiment analyzer, rule brain.
- `data/`: Models, local storage, repository.
- `memory/`: Memory manager for recall snippets.
- `personality/`: Personality and mode controller.
- `ui/`: Compose screens, navigation, theme, components.
- `utils/`: Utility generators.

## ▶️ Run locally
1. Install Android Studio (JDK 17).
2. Open project root.
3. Sync Gradle.
4. Run `app` module on emulator/device.

## 📦 Build APK
```bash
./gradlew :app:assembleDebug
```
Output:
`app/build/outputs/apk/debug/app-debug.apk`

## 🤖 AI Engine (No external API)
Goblin currently uses:
1. `SentimentAnalyzer` (keyword/rule mood detection).
2. `ContextEngine` (builds short context window from local chat history).
3. `RuleBasedBrain` (response generation by intent + mode).

### Upgrade path to local LLM
You can later swap `RuleBasedBrain` with:
- `llama.cpp` integration through Android NDK/JNI.
- ONNX runtime local models.
- Hybrid system: rule-router + local model generator.

## 🔒 Security and performance basics
- Local-only storage with bounded chat history (last 60 messages).
- No network permissions required.
- Minified release build enabled.
- Simple memory cap and lightweight response pipeline.

## ⚙️ GitHub Actions
Workflow file: `.github/workflows/android-build.yml`
- Sets up JDK 17 + Android SDK.
- Generates Gradle wrapper.
- Builds debug APK.
- Uploads APK as artifact on each push and PR.

---
Goblin is designed as a clean baseline to build a stronger offline AI companion.
