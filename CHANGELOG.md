# Changelog

## 2.0.0

### Changed (breaking)

- Counter rewritten around a pure `reduce(state, intent)` function and a one-shot effect channel.
- Packages and names changed:

| 1.x | 2.0.0 |
|---|---|
| `model.CounterModel(counter)` | `counter.CounterState(count)` |
| `intent.CounterIntent.IncrementIntent` | `counter.CounterIntent.Increment` |
| `intent.CounterIntent.DecrementIntent` | `counter.CounterIntent.Decrement` |
| `viewModel.CounterViewModel.model` | `counter.CounterViewModel.state` |
| `ui.view.CounterView` | `counter.CounterScreen` |
| `ui.activities.MainActivity` | `MainActivity` |
| `ui.theme` | `theme` |

### Added

- `Reset` intent and a milestone snackbar effect every 10 increments.
- Unit tests for the reducer and view model, a Compose UI test, and a CI workflow.
- `llms.txt`, `CLAUDE.md` and a screenshot.

### Build

- Gradle 9.6, AGP 9.5 with built-in Kotlin, Kotlin 2.2, JVM 17, Compose BOM 2025.10.
- Versions moved to `gradle/libs.versions.toml`; AppCompat and the Material XML library removed.
