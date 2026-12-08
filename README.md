# Android MVI Sample

The smallest correct Model-View-Intent (MVI) sample for Android: a counter in Jetpack Compose with a
pure reducer, one-shot effects and tests, and no extra libraries.

<img src="docs/screenshot.png" alt="Counter screen showing a milestone snackbar" width="270">

## How it works

```
 View ──Intent──▶ ViewModel ──reduce(state, intent)──▶ State ──▶ View
                      └──────────── Effect (one-shot) ──────────▶ View
```

| Piece | File | Role |
|---|---|---|
| State | `CounterState.kt` | One immutable value the screen renders |
| Intent | `CounterIntent.kt` | Everything the user can do: `Increment`, `Decrement`, `Reset` |
| Reducer | `CounterReducer.kt` | Pure `reduce(state, intent)`, plus `effectFor` for one-shot effects |
| Effect | `CounterEffect.kt` | Events that must happen once (a snackbar), not stored in state |
| ViewModel | `CounterViewModel.kt` | Holds `StateFlow<CounterState>` and a `Channel` of effects |
| View | `CounterScreen.kt` | Stateless `CounterContent(state, onIntent)` plus the stateful `CounterScreen` |

Data flows one way. The View never changes state: it sends an Intent, the reducer returns the next
State, and the View renders it. Effects go through a `Channel`, so a snackbar is shown once and not
again after a rotation.

## Features

- Increment, decrement and reset.
- A "Milestone" snackbar every 10 increments, shown as a one-shot effect.
- `collectAsStateWithLifecycle` for lifecycle-aware collection.

## Run and test

```
./gradlew installDebug          # run on a device or emulator
./gradlew test                  # reducer and view model unit tests
./gradlew connectedAndroidTest  # Compose UI test
```

Requires JDK 17 or newer. Built with AGP 9, Gradle 9, Kotlin 2.2 and Compose BOM 2025.10.

## Project layout

```
app/src/main/java/com/sharmadhiraj/android_mvi_sample/
  MainActivity.kt
  counter/   State, Intent, Effect, Reducer, ViewModel, Screen
  theme/
```

Versions live in `gradle/libs.versions.toml`.

## Contributing

Issues and pull requests are welcome. Please keep the sample small: every addition should help explain MVI.
