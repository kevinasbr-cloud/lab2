# Lab #2 & Lab #3 — Word Counter & Automated Tests

An Android application built in Kotlin for Mobile Application Development that analyzes user-entered text and displays key text metrics alongside a runtime calculation history.

- **Branch `master`** contains the Lab #2 Word Counter app.
- **Branch `lab3`** builds on `master` by adding Lab #3 JUnit unit tests and Espresso UI tests.

## Features

- **4 Text Metrics (`TextMetricsCalculator`)** — Counting logic is isolated in `TextMetricsCalculator.kt` (`TextMetrics` data class + `TextMetricsCalculator` object) and computes:
  - **Sentences** — splits on sentence-ending punctuation (`.`, `!`, `?`) while avoiding decimal points inside numbers.
  - **Words** — matches Unicode letter sequences, including contractions and hyphenated words.
  - **Punctuation marks** — counts punctuation marks (treating ellipses as a single mark and ignoring decimal/thousands separators inside numbers).
  - **Numbers** — matches integer and decimal/formatted numeric tokens.
- **Test Sentence Generator** — The **Generate Test** button cycles through built-in sample sentences to quickly populate the input field for testing.
- **Runtime History & Rotation State Preservation** — Each calculation is prepended to a `ListView` history list (`"<input>" => sentences, words, punctuation, numbers`). History entries, the latest results display, and the sample sentence index are preserved across screen rotations via `onSaveInstanceState`.
- **Empty-Input Validation** — Attempting to count blank or whitespace-only input shows a `Toast` prompt instead of recording an empty calculation.
- **`strings.xml` Localization** — All UI labels, formatted result/history templates, error messages, and sample sentences are externalized in `app/src/main/res/values/strings.xml`.

## Lab #3 Changes — Automated Tests

This branch adds unit and instrumented UI tests without modifying the app source code from Lab #2:

- **Unit Tests** — `app/src/test/java/com/example/lab2/TextMetricsCalculatorTest.kt` (8 JUnit tests)
  - Empty and blank (whitespace-only) input return all zeros.
  - Normal text counts sentences, words, punctuation marks, and numbers accurately.
  - Mid-sentence and trailing ellipses (`...`) count as a single punctuation mark and split sentences only when text follows.
  - Decimal and grouping-separator numbers (`3.14`, `1,000`) are not split or counted as punctuation.
  - Standalone formatted numbers count as 1 sentence and 1 number each.
  - Punctuation-only input counts only punctuation marks (0 sentences, words, numbers).
- **UI Tests (Espresso)** — `app/src/androidTest/java/com/example/lab2/MainActivityTest.kt` (5 instrumented tests)
  - Entering text and tapping **Count** updates `textViewResults` and hides the empty-history message.
  - Empty or blank input keeps the placeholder text and empty-history message visible.
  - Tapping **Generate Test** populates the input field from `R.array.sample_sentences` and cycles to the next sample.
  - Counting multiple entries updates `listViewHistory` with the newest entry first.
  - Submitting blank input after a valid count preserves the previous results and history.

### Running Tests

Run unit tests (local JVM):

```powershell
.\gradlew.bat testDebugUnitTest
```

Run Espresso UI tests (requires a connected device or running emulator):

```powershell
.\gradlew.bat connectedDebugAndroidTest
```

## Project Structure

```text
app/src/
├── main/
│   ├── java/com/example/lab2/
│   │   ├── MainActivity.kt            # UI wiring, validation, history list, state preservation
│   │   └── TextMetricsCalculator.kt   # Standalone text metric calculation module
│   └── res/
│       ├── layout/activity_main.xml   # Input field, Count/Generate Test buttons, results, and history ListView
│       └── values/strings.xml         # Externalized strings and sample_sentences array
├── test/java/com/example/lab2/
│   └── TextMetricsCalculatorTest.kt   # Lab #3 JUnit unit tests for TextMetricsCalculator
└── androidTest/java/com/example/lab2/
    └── MainActivityTest.kt            # Lab #3 Espresso UI tests for MainActivity
```

## Requirements

- Android Studio (with Android SDK API 37 installed)
- JDK 11+
- Android device or emulator running **Android 7.0 (API 24)** or higher

## Build & Run in Android Studio

1. Open Android Studio and choose **File > Open...**, then select the `lab2` project directory.
2. Wait for Gradle sync to complete.
3. Select a target emulator or connected Android device (API 24+) in the toolbar.
4. Click **Run** (`Shift + F10` on Windows/Linux, `Ctrl + R` on macOS) to build and launch the **Word Counter** app.

### Command Line (Optional)

```bash
./gradlew assembleDebug
```

On Windows PowerShell:

```powershell
.\gradlew.bat assembleDebug
```
