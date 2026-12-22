# Lab #2 — Word Counter

An Android application built in Kotlin for Mobile Application Development (MADT Lab #2) that analyzes user-entered text and displays key text metrics alongside a runtime calculation history.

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

## Project Structure

```text
app/src/main/
├── java/com/example/lab2/
│   ├── MainActivity.kt            # UI wiring, validation, history list, state preservation
│   └── TextMetricsCalculator.kt   # Standalone text metric calculation module
└── res/
    ├── layout/activity_main.xml   # Input field, Count/Generate Test buttons, results, and history ListView
    └── values/strings.xml         # Externalized strings and sample_sentences array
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
