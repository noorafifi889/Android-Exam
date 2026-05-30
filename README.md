# Android Exam Project – Setup Guide

## Package name
com.exam.myapp

---

## How to use these files in Android Studio

1. Open Android Studio → **New Project** → **Empty Views Activity**
   - Name: ExamApp
   - Package: `com.exam.myapp`
   - Language: **Java**
   - Min SDK: 24

2. **Replace** the generated files with the files in this folder:

| File in this folder | Destination in Android Studio |
|---|---|
| `AndroidManifest.xml` | `app/src/main/AndroidManifest.xml` |
| `MainActivity.java` | `app/src/main/java/com/exam/myapp/` |
| `ModeActivity.java` | `app/src/main/java/com/exam/myapp/` |
| `TabPagerAdapter.java` | `app/src/main/java/com/exam/myapp/` |
| `TabFragment.java` | `app/src/main/java/com/exam/myapp/` |
| `activity_main.xml` | `app/src/main/res/layout/` |
| `activity_mode.xml` | `app/src/main/res/layout/` |
| `fragment_tab.xml` | `app/src/main/res/layout/` |
| `popup_mode.xml` | `app/src/main/res/menu/` *(create menu folder if missing)* |
| `app/build.gradle` | `app/build.gradle` (replace whole file) |

3. Click **Sync Now** when prompted (Gradle sync).

4. Run the app.

---

## Features implemented

| Requirement | How |
|---|---|
| Email + Password TextWatcher | `MainActivity.java` – shared TextWatcher enables Login only when email is valid AND password ≥ 6 chars |
| Double-back-press exit | `onBackPressed()` in MainActivity with Snackbar |
| TabLayout + ViewPager2 (3 tabs) | `ModeActivity` + `TabPagerAdapter` + `TabFragment` |
| Back from tab 2/3 → tab 1 | `OnBackPressedCallback` in ModeActivity |
| Back from tab 1 → MainActivity | same callback, goes to MainActivity with FLAG_ACTIVITY_CLEAR_TOP |
| PopupMenu (Light/Night/System) | `showPopupMenu()` in ModeActivity, menu defined in `res/menu/popup_mode.xml` |
| Up button (ancestral navigation) | `parentActivityName` in Manifest + `onOptionsItemSelected` override |
