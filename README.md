# 📱 Appium + Java | December 2026 Batch

Welcome! This repository contains our **day-wise notes and Java automation examples**. Follow the PDFs, practice the code, and learn one topic at a time.

## 📚 Start here

- **[Day-wise PDF notes](https://github.com/SDET-Pearhamesh/Appium-December_2026_Batch/tree/main/01-Day-Wise-Material)**
- **[Java automation code](https://github.com/SDET-Pearhamesh/Appium-December_2026_Batch/tree/main/src/test/java/com/demo)**

## ✅ What we've covered

| Day | Topics |
| --- | --- |
| 01 | Manual vs automation testing; Appium introduction |
| 02 | Mobile apps, Android Studio, emulators, Appium tools |
| 03 | ADB, UiAutomator2, locators, GitHub and Jenkins basics |
| 04 | First Appium test with Java and TestNG |
| 05 | Basic mobile commands, element states and waits |
| 06 | Buttons, checkboxes, radio buttons, toggles and dropdowns |
| 07 | Double tap and scrolling with `UiScrollable`; TestNG annotations |
| 08 | Long press, pinch open (zoom in) and pinch close (zoom out) |
| 09 | `scrollGesture`, `swipeGesture`, `flingGesture` and TestNG `priority` |

## ▶️ How to run the tests

1. Install **Java, IntelliJ IDEA, Node.js, Appium, UiAutomator2 and Android SDK Platform-Tools**. Have an Android emulator or a USB-debugging-enabled Android phone ready.
2. Clone the repository in IntelliJ using **Get from VCS**:

   ```text
   https://github.com/SDET-Pearhamesh/Appium-December_2026_Batch.git
   ```
3. Open the project and let Maven load the `pom.xml` dependencies.
4. Connect your device and check it:

   ```bash
   adb devices
   ```
5. Start the Appium server in a separate terminal:

   ```bash
   appium
   ```
6. In the Java test class, update the **device ID / UDID**, **Android version (if specified)** and **local APK path** to match your computer.
7. Run the test using the green **Run** icon in IntelliJ.

> **Important:** The device ID and APK path shown in class are examples from the trainer's machine. Use your own. The Appium server must stay running during execution.

## 🔄 Get the latest notes and code

In your local project folder, run:

```bash
git switch main
git pull origin main
```

Save your local changes before pulling. Do not push directly to `main` unless instructed.

## 🛠️ Common fixes

| Problem | Check |
| --- | --- |
| Device not found | USB debugging / emulator; `adb devices` |
| Appium connection refused | Run `appium` and check port `4723` |
| APK file not found | Fix `options.setApp(...)` path |
| Java import errors | Reload Maven dependencies |
| Element not found | Check locator and screen in Appium Inspector |

**Practice the examples yourself. If you're stuck, share the error message or screenshot with the trainer.** 🚀
