# Catat Tanam

A small Android app for people who forget to water their plants: write down each plant and how often it needs water.

**This app was written entirely by an AI coding agent that followed the [app-from-zero](https://github.com/fachrizalmrsln/app-from-zero) skill (version 1.0.0), starting from an empty folder.** No line of code was typed by a person. It is published as it came out, as evidence of what the skill produces.

**Status: in progress.** Feature 1 of 2 is built. This repository is updated as the work goes on.

| List, with "Saved / Undo" | Empty state | Add form | Dark |
|---|---|---|---|
| <img src="docs/screenshots/list-light.png" width="200" alt="Plant list with a Saved message and an Undo button"> | <img src="docs/screenshots/empty-light.png" width="200" alt="Empty state with a leaf icon and an Add plant button"> | <img src="docs/screenshots/form-light.png" width="200" alt="Add plant form with interval chips"> | <img src="docs/screenshots/list-dark.png" width="200" alt="Plant list in dark mode"> |

More: [custom interval](docs/screenshots/form-other-light.png), [form in dark](docs/screenshots/form-dark.png), [large text](docs/screenshots/list-large.png), [rotated with keyboard](docs/screenshots/form-rotated.png).

The app's texts are Indonesian, the language of its audience.

## How it was made

```mermaid
flowchart LR
    A[Empty folder] --> B[1 Idea<br/>interview, APP_PLAN.md]
    B --> C[2 Setup<br/>empty app that builds]
    C --> D[3 Build<br/>feature 1]
    D --> E[Feature 2<br/>todo]
    E -.-> F[4 Check]
    F -.-> G[5 Release]
    style D fill:#b1f1bc,stroke:#2e6b3f
    style E stroke-dasharray: 4 4
```

1. **Idea.** The agent asked who the app is for, what it must do, which phone, where data is kept. The answers are in [`APP_PLAN.md`](APP_PLAN.md), which the skill writes and reads again in each session.
2. **Setup.** The agent created the project with the Android CLI and built it (commit `76c1b3b`).
3. **Build, feature 1.** The agent offered three looks; the calm green was chosen. It sketched the screens as text, built the main screen with sample content, looked at it on an emulator, then built the rest (commit `d91a9a2`).

**Who played the user.** Not a real beginner. An AI played "Budi", a beginner with scripted short answers, which is why the app ID is `com.budi.catattanam`. Every "yes, that is right" in the plan comes from that script. The agent was `claude-sonnet-5-6`, on 1 January 2027, on a Mac with the Android tools already installed.

## What was checked, and what was not

| Check | Result |
|---|---|
| `./gradlew assembleDebug testDebugUnitTest lintDebug` | passes; 3 unit tests, 0 failures; lint 0 errors, 17 warnings |
| `./gradlew assembleRelease` | passes (unsigned) |
| Seen on an emulator (API 37, Pixel 4 profile) | list, empty state and form in light, dark, large text (1.3) and rotated |
| Keyboard's own button on the name field | saves, adds no new line |
| Data after closing and opening the app | still there |
| Sample plant names in the release APK | none (6 names searched) |
| Main task | 2 taps plus typing the name |

Not checked: a real phone, Android 7 (the lowest supported version), a screen reader (TalkBack), text larger than 1.3, very long plant names, tapping "Undo" on screen, motion and pressed states.

Known gaps in the app:

- A saved plant cannot be edited or deleted once the Undo message is gone. It is listed under Later in the plan.
- Rotated with the keyboard open, the form can be scrolled, but the field being typed in is partly hidden ([picture](docs/screenshots/form-rotated.png)).
- No splash screen library, and the release build is not signed or shrunk.
- 17 lint warnings: newer library versions, and two backup rule files the manifest does not use.

## Architecture

One activity, two screens, one view model, one file of data code. No dependency injection library, no database, no network.

```mermaid
flowchart TD
    subgraph UI["ui (Jetpack Compose, Material 3)"]
        L[PlantListScreen]
        F[AddPlantScreen]
        T[theme: Color, Theme, Type]
    end
    N[MainNavigation<br/>Navigation 3 back stack, Snackbar] --> L
    N --> F
    A[MainActivity] --> N
    A -- creates --> VM[PlantViewModel<br/>plants, lastDays, justAdded]
    N -- reads state, calls add / undo --> VM
    VM -- "save(plants, lastDays)" --> A
    A -- "encodePlants / decodePlants" --> D[data/Plant.kt]
    A <--> SP[(SharedPreferences<br/>file: plants)]
    A -. debug builds only .-> S[Sample.kt]
```

**Why so small.** The skill tells the agent to build the smallest set of behaviour that works, finished to a quality bar. Two screens and a list of short records do not need a database or layers of interfaces. The code says where that stops being true: `data/Plant.kt` carries a comment that the storage should move to Room once queries or thousands of records are needed.

### State and data flow: adding a plant

```mermaid
sequenceDiagram
    actor U as User
    participant F as AddPlantScreen
    participant N as MainNavigation
    participant VM as PlantViewModel
    participant A as MainActivity (save lambda)
    participant SP as SharedPreferences
    U->>F: types a name, taps an interval chip, taps Save
    F->>F: cleanName, parseDays, show an error if empty or out of range
    F->>N: onSave(name, days)
    N->>VM: add(name, days)
    VM->>VM: new Plant at the top, lastDays = days, justAdded = plant
    VM->>A: save(plants, lastDays)
    A->>SP: putString("plants"), putInt("last_days")
    N->>N: pop back to the list
    N-->>U: Snackbar "Tanaman disimpan" with "Urungkan" (10 s)
    opt User taps Urungkan
        N->>VM: undo(plant)
        VM->>A: save(plants, lastDays)
    end
```

State lives in `PlantViewModel` as Compose state (`mutableStateOf`), so the list redraws when it changes and survives rotation. The view model does not know about Android storage: it receives a `save` function. That is what lets the unit test run without a device, and what lets the sample mode pass a function that writes nothing.

### Navigation

```mermaid
stateDiagram-v2
    [*] --> Main
    Main --> AddPlant: Tambah tanaman
    AddPlant --> Main: Simpan (adds the plant)
    AddPlant --> Main: Back
```

Two keys (`Main`, `AddPlant`) on a Navigation 3 back stack. Both transitions check the top of the stack first, so a double tap cannot open the form twice or save twice.

### Storage

`SharedPreferences` file `plants`:

| Key | Type | Content |
|---|---|---|
| `plants` | String | one line per plant: `id<TAB>everyDays<TAB>lastWatered<TAB>name` |
| `last_days` | Int | the interval chosen last time, used as the default for the next plant |

The name is last so it may contain any character except tab and new line, which `cleanName` turns into spaces. A line that does not parse is skipped, not a crash. `android:allowBackup="true"`: Android's automatic backup may copy the data to the user's Google account, as agreed in the plan. Nothing else leaves the phone; the app asks for no permission.

## Code, file by file

`app/src/main/kotlin/com/budi/catattanam/`: 13 Kotlin files, 541 lines with the test and the two sample files.

| File | Lines | What it does |
|---|---|---|
| `MainActivity.kt` | 39 | The only activity. Builds `PlantViewModel` with either the stored plants and a `save` function that writes `SharedPreferences`, or (debug builds, launch flag) the sample list and a `save` that does nothing. Turns on edge-to-edge and sets the Compose content. |
| `Navigation.kt` | 54 | `MainNavigation`: the back stack, the two screen entries, and the "saved, undo" Snackbar, driven by `viewModel.justAdded`. |
| `NavigationKeys.kt` | 8 | The two destinations, `Main` and `AddPlant`, as serializable objects. |
| `data/Plant.kt` | 18 | `Plant(id, name, everyDays, lastWatered)`; `encodePlants` and `decodePlants` (text format above); `cleanName`; `parseDays` (accepts 1 to 365). Pure Kotlin, no Android imports. |
| `ui/PlantViewModel.kt` | 34 | Holds `plants` (newest first), `lastDays` and `justAdded`. `add` creates the plant with the next id and today's time as last watered; `undo` removes it. Both call `save`. |
| `ui/PlantListScreen.kt` | 98 | The list (cards with a leaf icon, name, "Siram tiap N hari"), the empty state (icon, one sentence, the add button), and the add button pinned at the bottom. Content is capped at 600 dp wide for tablets. New rows animate in (`animateItem`). |
| `ui/AddPlantScreen.kt` | 157 | The form. Name field focused on open with the keyboard up; interval chips 1, 2, 3, 7 and "Lainnya" (other), which reveals a number field that takes focus. The selected chip has a check mark, not only colour. Both fields are single-line and their keyboard button submits. Errors appear under the field and focus moves to it. |
| `ui/theme/Color.kt` | 39 | Full light and dark Material 3 colour schemes built from one leaf green, `#2E6B3F`. No dynamic colour: the chosen colour wins. |
| `ui/theme/Theme.kt` | 21 | `CatatTanamTheme`: picks the scheme from the system setting; one 12 dp corner for every shape. |
| `ui/theme/Type.kt` | 11 | The system font; plant names (`titleLarge`) made semi-bold so they are the first thing read. |

Other source sets:

| File | What it does |
|---|---|
| `app/src/debug/.../Sample.kt` | Ten realistic plant names, returned only when the app is started with `--ez sample true`. Used by the agent to look at a full screen. Kept in memory, never written. |
| `app/src/release/.../Sample.kt` | The same function returning `null`, so a release build compiles and contains no sample content. |
| `app/src/test/.../PlantTest.kt` | Three tests: saved plants read back the same (including a name with tab and new line); custom days reject `""`, `0`, `-1`, `366`, `abc`; add then undo calls `save` twice. |

Resources: `res/values/strings.xml` holds every text (plurals for "N hari"); four vector icons (`ic_leaf`, `ic_add`, `ic_back`, `ic_check`) drawn by the agent; the launcher icon is a vector for all Android versions.

## Design decisions

| Decision | Reason |
|---|---|
| One main colour, one corner size, spacing in multiples of 8 | The skill's quality bar: an identity of its own, not the template's |
| A new plant counts as watered today | No date field; one thing less to fill in |
| Interval as chips, the last choice preselected | One tap in place of typing; defaults do the work |
| "Saved" with Undo, no "Are you sure?" | Undo is faster than a confirmation for something reversible |
| Chip borders use `outline`, not the default `outlineVariant` | The default measured 1.62:1 against the background; `outline` is 4.27:1 (light) and 5.84:1 (dark) |
| The save button scrolls with the form | Pinned at the bottom it hid the fields when the phone was rotated |
| `SharedPreferences`, not Room | Two fields and a short list; upgrade path noted in the code |

## Build and run

Needs JDK 17 or newer and the Android SDK (API 37).

```sh
./gradlew assembleDebug testDebugUnitTest lintDebug
adb install -r app/build/outputs/apk/debug/app-debug.apk
adb shell am start -n com.budi.catattanam/.MainActivity
```

To see it filled with sample plants (debug build only, nothing is saved):

```sh
adb shell am force-stop com.budi.catattanam
adb shell am start -n com.budi.catattanam/.MainActivity --ez sample true
```

Stack: Kotlin 2.3.20, Jetpack Compose (BOM 2026.03.01), Material 3, Navigation 3 1.0.1, Android Gradle Plugin 9.0.1, min SDK 24, target SDK 37.

## Next

- Feature 2: show which plants need water today.
- Later: edit and delete a plant.
- Then the skill's Check stage (an audit of security, accessibility and the rest) and a run on a real phone.

## Licence

[MIT](LICENSE)
