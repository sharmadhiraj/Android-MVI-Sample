# Android MVI Sample

Minimal MVI counter in Jetpack Compose. Keep it small: every change must help explain MVI, no DI, database or navigation.

- State is one immutable data class; intents are a sealed interface; `reduce` is a pure function.
- One-shot events are effects sent through a `Channel`, never stored in state.
- Versions only in `gradle/libs.versions.toml`.
- Check with `./gradlew test lintDebug assembleDebug`.
