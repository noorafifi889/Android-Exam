# Android Exam – Form Validation, Navigation & Swipeable UI

**Student:** Nour Al-Afifi
**ID:** 2320222352
**Course:** Android Development II

---

## What this app does

A two-screen Android app built in Java.

**MainActivity** – Login screen with email/password validation using TextWatcher.
The Login button only activates when the email format is valid and password is 6+ characters.
Pressing back shows a Snackbar warning before exiting.

**ModeActivity** – Three swipeable tabs (First, Second, Third) using TabLayout and ViewPager2.
Pressing back from tab 2 or 3 returns to tab 1. Pressing back from tab 1 returns to login.
Includes a Set Mode button (Light / Night / System) and an Up button for ancestral navigation.
