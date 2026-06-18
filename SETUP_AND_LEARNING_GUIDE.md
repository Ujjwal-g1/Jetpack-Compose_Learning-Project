# Setup and Learning Companion

Use this file beside Android Studio while you run and modify the demo.

## 1. Recommended order

Do these in order:

1. Confirm Android Studio and SDK setup.
2. Open and sync the project.
3. Create an Android emulator or connect a physical device.
4. Run the unchanged app once.
5. Create the first Git commit.
6. Push `main` to a private personal GitHub repository.
7. Create one small learning branch for each exercise.
8. Learn the project screen by screen.

Do not start by updating every dependency. The project already builds. Learn from
a stable baseline first.

## 2. Prerequisite checklist

This computer was checked when the project was prepared:

- Android Studio: installed
- Android Studio bundled Java: JDK 21 installed
- Android SDK platforms: API 35 and API 36.1 installed
- Project compile/target SDK: API 35
- ADB: installed
- Git: installed
- VS Code: installed
- GitHub CLI (`gh`): not installed, but it is optional
- Android Virtual Devices: none created yet
- Project build: `assembleDebug` succeeds

The project compiles Java/Kotlin to Java 17 bytecode. Let Android Studio use its
bundled JDK; do not point Gradle at the old system Java 8 installation.

## 3. Open the project correctly

1. Start Android Studio.
2. Choose **Open**.
3. Select the project root folder:

   ```text
   C:\Users\ujjwa\OneDrive\Documents\New project
   ```

4. Select the folder itself, not the `app` subfolder.
5. If prompted, choose **Trust Project**.
6. Wait for Gradle sync and indexing to finish.

Expected project-level files:

```text
settings.gradle.kts
build.gradle.kts
gradlew.bat
app/
```

If Android Studio asks which JDK Gradle should use:

```text
Settings > Build, Execution, Deployment > Build Tools > Gradle
Gradle JDK: Embedded JDK / jbr-21
```

The `local.properties` file contains this computer's Android SDK location. It is
correctly excluded from Git because another computer may use a different path.

## 4. Create your first emulator

No emulator is currently configured.

1. In Android Studio, open **Tools > Device Manager**.
2. Select **Add a new device** or the `+` button.
3. Choose a common phone profile such as **Pixel 7** or **Medium Phone**.
4. Choose an Android 15 / API 35 system image.
5. Prefer a **Google APIs** image. A Play Store image is unnecessary for this
   fake-data demo.
6. Download the image if required.
7. Keep the default graphics and storage settings.
8. Name it something recognizable, such as `Pixel_7_API_35`.
9. Finish and start the emulator.

Later, create a tablet emulator such as Pixel Tablet to test the dashboard's
responsive layout.

If the emulator will not start:

- Confirm CPU virtualization is enabled in BIOS/UEFI.
- In Windows Features, enable **Windows Hypervisor Platform** if Android Studio
  recommends it.
- Close memory-heavy applications.
- Use a physical Android device if the computer struggles with the emulator.

## 5. Physical-device alternative

1. On the Android phone, enable Developer options by tapping **Build number**
   seven times in the phone's About screen.
2. Enable **USB debugging**.
3. Connect the phone by USB.
4. Accept the phone's RSA debugging prompt.
5. Select the phone in Android Studio's device picker.

On Windows, some manufacturers require an OEM USB driver.

## 6. Run the app

1. Wait until the emulator is fully at its home screen.
2. In Android Studio's top toolbar, select the `app` run configuration.
3. Select the emulator or physical device.
4. Click the green Run button.

The expected flow is:

```text
Signup -> Dashboard walkthrough -> Grade selection -> Lesson detail
```

Use this demo login:

```text
Email: learner@example.com
Password: compose
```

Things to verify on the first run:

- The signup button stays disabled for invalid input.
- Valid input enables the button.
- Signup navigates to the dashboard.
- The walkthrough highlights grades, then lessons.
- Grade selection animates after the walkthrough is complete.
- Locked lessons do not open.
- Unlocked lessons navigate to the placeholder detail screen.
- The replay icon starts the walkthrough again.

## 7. Useful build commands

Run these from PowerShell in the project root:

```powershell
.\gradlew.bat assembleDebug
```

This compiles and packages the debug APK.

```powershell
.\gradlew.bat clean assembleDebug
```

Use a clean build only when normal rebuilding behaves strangely. It is slower
and should not be your automatic response to every error.

The generated APK is:

```text
app\build\outputs\apk\debug\app-debug.apk
```

Android Studio actions:

- **Run** builds and installs the app.
- **Apply Changes** attempts to update a running app faster.
- **Build > Make Project** compiles without launching.
- **Logcat** shows application logs and crashes.

## 8. Should this go on GitHub first?

Yes. Make the first commit after confirming the unchanged app runs. A private
personal repository is ideal while learning.

Benefits:

- You always have a known working baseline.
- Every exercise can live on a small branch.
- You can compare changes instead of relying on memory.
- Breaking the demo becomes harmless.
- Pull requests give you a clean self-review habit.

Do not commit:

- `local.properties`
- `.idea/`
- `.gradle/`
- `build/`
- APK files

The project's `.gitignore` already excludes these.

## 9. Create the first local commit

Before committing, configure your Git identity once:

```powershell
git config --global user.name "Your Name"
git config --global user.email "your-github-email@example.com"
```

Inspect what will be committed:

```powershell
git status
git diff
```

Create the baseline commit:

```powershell
git add .
git commit -m "Initial Jetpack Compose migration demo"
git branch -M main
```

At this point `main` should represent the clean, working demo.

## 10. Create the GitHub repository

On GitHub:

1. Select **New repository**.
2. Use a name such as `compose-migration-demo`.
3. Choose **Private** initially.
4. Do not initialize it with a README, `.gitignore`, or license because those
   already exist locally.
5. Create the repository.
6. Copy its HTTPS URL.

Connect and push:

```powershell
git remote add origin https://github.com/YOUR_USERNAME/compose-migration-demo.git
git push -u origin main
```

GitHub may open a browser for authentication. GitHub CLI is not required.

Confirm the setup:

```powershell
git remote -v
git status
```

Expected status:

```text
On branch main
nothing to commit, working tree clean
```

## 11. Branch workflow for every exercise

Use one small branch per concept:

```powershell
git switch main
git pull
git switch -c learning/change-grade-color
```

Make one focused change. Then:

```powershell
.\gradlew.bat assembleDebug
git status
git diff
git add app/src/main/java/com/example/composemigrationdemo/ui/components/GradeBall.kt
git commit -m "Practice changing selected grade color"
git push -u origin learning/change-grade-color
```

You can open a pull request on GitHub, review your own diff, and merge it into
`main`. For tiny experiments that you do not want to keep, simply leave the
branch unmerged.

Suggested branch names:

```text
learning/signup-confirm-password
learning/change-grade-color
learning/add-grade-seven
learning/lesson-selected-message
learning/walkthrough-third-step
learning/tablet-layout
```

Before switching branches, commit or intentionally stash current work:

```powershell
git stash push -m "unfinished lesson experiment"
git switch main
```

Restore it later:

```powershell
git switch your-branch-name
git stash pop
```

## 12. Android Studio or VS Code?

Use Android Studio as the primary IDE for this project.

Android Studio gives you:

- Gradle sync and Android-aware error reporting
- Compose previews and interactive previews
- Emulator and Device Manager
- Logcat and debugger
- Resource and manifest tooling
- Layout Inspector and recomposition tools
- Navigation between composables and Android APIs

VS Code is optional for:

- Reading Markdown guides
- Quick Git commands
- Editing notes
- Comparing files in a lightweight window

Opening the same project in both is technically possible, but it is not a better
learning approach. Both editors can watch and format the same files, and Android
Studio already consumes substantial memory while an emulator is running.

Recommendation for the first week:

- Code, run, debug, and use Git in Android Studio.
- Keep this guide open in Android Studio or a browser.
- Use VS Code only if you strongly prefer it for Markdown or Git diffs.
- Never edit the same file unsaved in both editors.

## 13. Learn the project in this order

### Stop 1: App entry point

Open:

```text
app/src/main/java/com/example/composemigrationdemo/MainActivity.kt
```

Observe:

- `ComponentActivity`
- `setContent` replacing `setContentView`
- The app theme wrapping the composable tree
- `AppNavHost` becoming the root UI

XML comparison:

```text
setContentView(R.layout.activity_main) -> setContent { AppNavHost() }
```

### Stop 2: Navigation

Open:

```text
navigation/AppNavHost.kt
```

Trace:

- `rememberNavController()`
- `NavHost`
- Signup destination
- Dashboard destination
- Lesson route with `lessonId`
- `popUpTo` removing signup from the back stack

While running, press the Android Back button from lesson detail and then from the
dashboard. Predict what will happen before pressing it.

### Stop 3: Signup state

Open these side by side:

```text
ui/screens/SignupScreen.kt
viewmodel/SignupViewModel.kt
```

Follow one email keystroke:

```text
OutlinedTextField
-> onValueChange
-> viewModel.onEmailChanged
-> StateFlow update
-> collectAsStateWithLifecycle
-> recomposition
-> field displays the new value
```

Notice the two kinds of state:

- Email/password: ViewModel state
- Password visibility: local `remember` state

This distinction is one of Compose's most important practical lessons.

### Stop 4: Layouts and modifiers

Stay in `SignupScreen.kt`.

Identify:

- `Box`: layering/alignment container
- `Column`: vertical layout
- `Spacer`: explicit spacing
- `Modifier.fillMaxWidth()`
- `Modifier.padding()`
- `Modifier.widthIn()`
- Conditional error text

Change one padding value, run again, and then undo it with Git.

### Stop 5: Dashboard state

Open:

```text
viewmodel/DashboardViewModel.kt
ui/screens/DashboardScreen.kt
```

Follow a grade click:

```text
GradeBall onClick
-> DashboardScreen callback
-> DashboardViewModel.selectGrade
-> DashboardUiState changes
-> DashboardScreen recomposes
-> selected GradeBall receives selected = true
```

No view is manually colored or invalidated. State changes; the UI description is
evaluated again.

### Stop 6: Lazy lists

In `DashboardScreen.kt`, find `GradeSection` and `LessonSection`.

Compare:

```text
RecyclerView            LazyRow / LazyColumn
Adapter list            grades / lessons
onCreateViewHolder      item composable
onBindViewHolder        composable parameters
notifyDataSetChanged    update state
```

Notice the stable `key = Grade::id` and `key = Lesson::id`.

### Stop 7: Reusable components

Open:

```text
ui/components/GradeBall.kt
ui/components/LessonBall.kt
```

Notice that the components receive state and callbacks as parameters. They do
not reach into an Activity or own the screen's selected ID.

This is state hoisting:

```kotlin
GradeBall(
    selected = grade.id == selectedGradeId,
    onClick = { onGradeClick(grade.id) },
)
```

### Stop 8: Drawables and animation

In the ball components, compare:

```text
shape drawable          CircleShape
solid color             Modifier.background
stroke                  Modifier.border
elevation/shadow        Modifier.shadow
ViewPropertyAnimator    animateFloatAsState / animateDpAsState
```

Change the spring damping in `GradeBall.kt`, finish the walkthrough, and tap
between grades to feel the result.

### Stop 9: Walkthrough layering

Open:

```text
ui/components/WalkthroughOverlay.kt
```

Study this after the basic screens. It uses more advanced drawing:

- `Box` layers content.
- `onGloballyPositioned` obtains target bounds.
- `Canvas` draws the dark overlay.
- `BlendMode.Clear` cuts out the spotlight.
- A conditional composable removes the entire overlay when complete.

While the walkthrough is active, `emphasizeSelection` is false. This suppresses
the normal selected-grade animation and styling so it does not compete with the
tutorial highlight.

### Stop 10: Responsive layout

In `DashboardScreen.kt`, find:

```kotlin
val isTablet = maxWidth >= 600.dp
```

The screen conditionally chooses phone or tablet content. This is the compact
Compose equivalent of maintaining separate `layout` and `layout-sw600dp` XML
trees for this demo.

Run on both a phone and tablet emulator and compare them.

## 14. Debugging while learning

### Use breakpoints

Add a breakpoint inside:

```text
SignupViewModel.submit
DashboardViewModel.selectGrade
DashboardViewModel.advanceWalkthrough
```

Run with the Debug button instead of Run. Trigger the action and inspect the
current state.

### Use Logcat

If the app crashes:

1. Open **View > Tool Windows > Logcat**.
2. Select the device and app process.
3. Look for `FATAL EXCEPTION`.
4. Read the first project filename and line number in the stack trace.

### Read the first useful error

Gradle and Kotlin can print many follow-up errors. Start with the first error that
points into this project's `.kt` or `.kts` files.

## 15. First learning session

Do only these tasks in the first session:

1. Run the unchanged app.
2. Trace signup navigation.
3. Trace a grade click from UI to ViewModel and back.
4. Create `learning/change-grade-color`.
5. Change the selected grade color.
6. Build and run.
7. Inspect `git diff`.
8. Commit the change.

That is enough. Compose becomes clearer through repeated small state-to-UI loops,
not through reading every API before touching the code.

## 16. First-week plan

### Day 1

Run the project, understand `setContent`, navigation, `Column`, `Box`, and
modifiers. Change a color and spacing value.

### Day 2

Study signup state. Add confirm-password UI and validation on a branch.

### Day 3

Study `LazyRow`, reusable balls, stable keys, and click callbacks. Add Grade 7.

### Day 4

Study selected and locked lesson states. Add a conditional selected-lesson
message.

### Day 5

Study Compose animation. Tune the grade bounce and add `AnimatedVisibility`.

### Day 6

Study the walkthrough overlay and add a third tutorial step.

### Day 7

Run phone and tablet emulators. Then recreate one small component from your real
XML app as an isolated composable.

## 17. Rules that prevent confusion

- Keep `main` working.
- Use one branch per experiment.
- Build after small changes.
- Read state flow before visual styling.
- Do not upgrade dependencies during the first learning week.
- Do not copy the entire real app into Compose at once.
- Migrate one leaf component, then one bounded screen.
- Prefer Android Studio for Android-specific work.
- Commit working milestones, not every accidental keystroke.
- When stuck, return to the last clean commit and compare the diff.

## 18. Official references

- Android Studio installation:
  https://developer.android.com/studio/install
- Create and manage virtual devices:
  https://developer.android.com/studio/run/managing-avds
- Run on a physical device:
  https://developer.android.com/studio/run/device
- Jetpack Compose tutorial:
  https://developer.android.com/develop/ui/compose/tutorial
- Compose state:
  https://developer.android.com/develop/ui/compose/state
- Compose layout basics:
  https://developer.android.com/develop/ui/compose/layouts/basics
- Lazy lists:
  https://developer.android.com/develop/ui/compose/lists
- Create a GitHub repository:
  https://docs.github.com/en/repositories/creating-and-managing-repositories/creating-a-new-repository

