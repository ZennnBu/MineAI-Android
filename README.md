# MineAI

A standalone Android AI assistant project. It is not connected to Minecraft.

## Current stage
- Kotlin + Jetpack Compose Android application shell.
- Premium dark interface with gold accents.
- GitHub Actions workflow that builds and uploads a debug APK.
- Offline model inference is the next integration milestone; the current UI is not yet connected to an AI model.

## Build
Open the repository's **Actions** tab and run **Build MineAI APK**, or push to `main`. Download the `MineAI-debug-apk` artifact from the completed workflow run.

## Local AI plan
The app is designed for on-device inference. A compatible quantized model will be distributed separately from the APK because model files are large. No paid AI API is planned.
