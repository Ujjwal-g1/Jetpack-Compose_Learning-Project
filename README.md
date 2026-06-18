# Compose Migration Demo

A deliberately small Jetpack Compose app for developers moving from XML layouts,
Activities, RecyclerView adapters, drawable XMLs, and mobile/tablet resource variants.
It uses Kotlin, Material 3, Navigation Compose, ViewModels, and fake data only.

For complete machine setup, emulator creation, GitHub workflow, branch practice,
and a file-by-file guided study session, read
[`SETUP_AND_LEARNING_GUIDE.md`](SETUP_AND_LEARNING_GUIDE.md).

## Run the demo

1. Open this folder in a recent stable Android Studio.
2. Let Gradle sync and install Android SDK 35 if Android Studio asks.
3. Select the `app` run configuration.
4. Run on an emulator or device running Android 7.0 (API 24) or newer.
5. Sign up with any valid email and a password of at least six characters. For
   example: `learner@example.com` / `compose`.

The project uses Java 17 bytecode. Android Studio's bundled JDK is recommended.

## Project map

```text
data/model       Grade, Lesson, WalkthroughStep
data/fake        Fake data provider
viewmodel        Screen UI state and events
ui/components    Reusable grade ball, lesson ball, walkthrough overlay
ui/screens       Signup, dashboard, lesson detail
ui/theme         Material 3 colors and theme
navigation       Navigation Compose graph
```

The architecture is intentionally one app module with screen ViewModels. There is
no repository/use-case/domain layer because fake data and migration concepts are
the point of this exercise.

## What each screen teaches

### Signup

- `Column`, `Box`, `Modifier`, spacing, and Material 3 fields/buttons
- ViewModel state exposed as `StateFlow`
- `remember { mutableStateOf(...) }` for password visibility
- Basic validation and enabled/disabled button state
- Conditional supporting text instead of `View.GONE`
- Navigation after a mock action

### Dashboard

- `LazyRow` as a horizontal RecyclerView replacement
- `LazyColumn` as a vertical RecyclerView replacement
- Reusable item composables instead of adapters and ViewHolders
- State hoisting through `selected` values and `onClick` callbacks
- ViewModel-owned grade and lesson selection
- Recomposition when selection state changes
- `animateFloatAsState`, `animateDpAsState`, and a spring animation
- Responsive phone/tablet layout with `BoxWithConstraints`

### Lesson components

- One `LessonBall` composable renders normal, selected, and locked states
- `Modifier.shadow`, `background`, `border`, and `CircleShape` replace common
  drawable XML combinations
- Click handling is disabled declaratively for locked lessons

### Walkthrough overlay

- `Box` layers the dashboard and overlay
- `onGloballyPositioned` measures the target
- `Canvas` and `BlendMode.Clear` create the spotlight
- Conditional UI displays and removes the walkthrough
- Selected-grade emphasis is deliberately neutral while the walkthrough is active

### Lesson detail

- A small destination with an integer navigation argument
- Back navigation without another Activity

## XML-to-Compose mapping

| XML/View approach | Compose approach |
|---|---|
| XML layout file | A tree of composable functions |
| `LinearLayout` vertical | `Column` |
| `LinearLayout` horizontal | `Row` |
| `FrameLayout` layering | `Box` |
| RecyclerView adapter | `LazyRow` / `LazyColumn` content DSL |
| ViewHolder binding | An item composable receiving model data |
| drawable XML | `Modifier.background`, `border`, `shadow`, and `shape` |
| `ViewPropertyAnimator` | `animate*AsState`, `AnimatedVisibility`, or transitions |
| `View.GONE` / `View.VISIBLE` | `if (condition) { Composable() }` |
| `layout-sw600dp` | Constraints/window size logic choosing a layout |
| `setOnClickListener` | `Modifier.clickable` or component `onClick` |
| `findViewById` / ViewBinding | Direct parameters and state reads |
| `notifyDataSetChanged()` | Update state; Compose recomposes affected UI |
| Activity navigation | Navigation Compose destinations |

## The important mental model

A composable describes what the UI should look like for the current state. When
state changes, Compose calls relevant composables again. This is recomposition.
Do not manually mutate views; update state and let the UI description follow it.

State hoisting means a reusable component receives:

```kotlin
selected = lesson.id == selectedLessonId
onClick = { onLessonClick(lesson) }
```

The item can render and report events, while its parent or ViewModel owns the
actual selection state. This is similar to an adapter callback, but without the
adapter and ViewHolder machinery.

`Modifier` is an ordered chain that adds layout, drawing, behavior, semantics, or
input handling. Order matters: `padding().background()` is different from
`background().padding()`.

## Two-hour learning path

1. Run the app and read `MainActivity`, `AppNavHost`, and `SignupScreen`.
2. Change text, spacing, and colors; use Android Studio previews if desired.
3. Read `GradeBall` and change its size and spring values.
4. Trace one click: `GradeBall` -> callback -> `DashboardViewModel` -> state update
   -> recomposition.
5. Read `LessonBall` and compare it with a ViewHolder plus drawable XML.
6. Read the phone/tablet branch and resize an emulator or preview.
7. Read `WalkthroughOverlay` last; Canvas drawing is useful but less fundamental.

## One-day learning path

### Morning

- Rebuild the signup screen from memory.
- Add a confirm-password field and validation.
- Add `@Preview` functions for the reusable components.
- Experiment with `Row`, `Column`, `Box`, weights, padding, and modifier order.

### Afternoon

- Add more grades and lessons.
- Add an empty lesson state using conditional rendering.
- Add a small `AnimatedVisibility` message when a lesson is selected.
- Move one piece of local `remember` state into a ViewModel and compare behavior.

### Evening

- Build one small screen from your real XML app in Compose.
- Keep its existing repository/business logic and replace only the UI.
- Write down which drawable XMLs became modifiers and which adapters became lazy
  lists.

## One-week migration practice path

### Day 1: Foundations

Recreate simple login/signup XML screens. Practice layouts, fields, buttons,
modifiers, resources, previews, and conditional UI.

### Day 2: Reusable components

Convert chips, year balls, lesson balls, headers, and loading/error components.
Make each component stateless where practical.

### Day 3: Lists

Convert one RecyclerView screen to `LazyColumn` or `LazyRow`. Learn stable keys,
item spacing, content padding, and list state.

### Day 4: Screen state

Expose immutable UI state from an existing ViewModel. Replace view mutations with
events and state updates. Observe recomposition with the Layout Inspector.

### Day 5: Navigation and interop

Add one Compose destination to the existing app, or host Compose inside an XML
screen with `ComposeView`. Incremental migration is usually safer than a rewrite.

### Day 6: Responsive layouts and overlays

Recreate one `layout-sw600dp` screen with window/constraint-based decisions.
Convert a walkthrough or dashboard overlay using `Box`.

### Day 7: Production practice

Migrate one bounded real feature end to end. Add tests, accessibility labels,
loading/error states, and design review. Record reusable migration patterns for
the rest of the team.

## Small exercises

- Change the selected grade color in `GradeBall.kt`.
- Add a new grade in `FakeDataProvider.kt`.
- Toggle or add a locked lesson state.
- Add another `WalkthroughStep` and point it at an existing target.
- Make the selected grade bounce more by changing the spring damping/stiffness.
- Move `passwordVisible` from `remember` to `SignupViewModel` and decide whether
  that state really belongs there.

## Suggested real-project migration strategy

Start with leaf UI: a ball, card, empty state, or form. Then migrate one screen
while keeping existing repositories and ViewModels. Compose and XML can coexist,
so there is no need for a risky whole-app rewrite. Keep state ownership explicit,
prefer immutable UI state, and avoid passing Activities or Views into composables.
