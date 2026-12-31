# Secret AI

Starter Android app for a planned hybrid assistant.

## Planned architecture
- Online mode: Gemini API
- Local mode: Gemma with LiteRT-LM
- Later modules: web search, conversation memory, offline operation, and mode switching

## Current status
This is only the initial Android UI and GitHub Actions debug-build setup.
Gemini, Gemma/LiteRT-LM, web search, and persistent memory are **not integrated yet**.
The first goal is to get a clean APK build before adding those modules one by one.

## Build
GitHub Actions runs on pushes to `main` or manually via `workflow_dispatch`.
The debug APK is uploaded as the `SecretAI-debug` workflow artifact.
