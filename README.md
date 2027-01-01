<div align="center">

# 📱 Appium Automation with Java

### December 2026 Batch | Android | UiAutomator2 | TestNG

![Java](https://img.shields.io/badge/Java-17-F4C7AB?style=for-the-badge&labelColor=30364A)
![Appium](https://img.shields.io/badge/Appium-Mobile_Automation-BED9F5?style=for-the-badge&labelColor=30364A)
![Android](https://img.shields.io/badge/Android-UiAutomator2-BBE7CF?style=for-the-badge&labelColor=30364A)
![TestNG](https://img.shields.io/badge/Testing-TestNG-E4D4F7?style=for-the-badge&labelColor=30364A)

**Learn one concept. Run one example. Build confidence with real mobile automation.**

[📚 Course material](./01-Day-Wise-Material) · [💻 Java tests](./src/test/java/com/demo) · [⚙️ Maven configuration](./pom.xml)

</div>

---

## About this repository

This repository contains day-wise Appium reference material and simple Java automation examples. The main application used for Android practice is **API Demos**. Mobile browser, Google Maps and system-level examples are used where they make a particular concept easier to demonstrate.

## Technology stack

| Technology | Purpose |
|---|---|
| Java | Programming language |
| Appium | Mobile automation framework |
| UiAutomator2 | Android automation driver |
| TestNG | Test execution and annotations |
| Maven | Dependency management |
| IntelliJ IDEA | Development environment |
| Appium Inspector | Inspecting mobile elements |
| ADB | Communication with Android devices |

## Day-wise learning roadmap

| Day | Topics covered | Branch |
|:---:|---|:---:|
| 01 | Manual testing, automation testing and Appium introduction | [DAY-01](https://github.com/SDET-Pearhamesh/Appium-December_2026_Batch/tree/DAY-01) |
| 02 | Mobile app types, Android Studio, emulator and Appium tools | [DAY-02](https://github.com/SDET-Pearhamesh/Appium-December_2026_Batch/tree/DAY-02) |
| 03 | ADB, UiAutomator2, appPackage, appActivity and basic locators | [DAY-03](https://github.com/SDET-Pearhamesh/Appium-December_2026_Batch/tree/DAY-03) |
| 04 | First Appium test with Java and TestNG | [DAY-04](https://github.com/SDET-Pearhamesh/Appium-December_2026_Batch/tree/DAY-04) |
| 05 | Basic element commands, element states and waits | [DAY-05](https://github.com/SDET-Pearhamesh/Appium-December_2026_Batch/tree/DAY-05) |
| 06 | Checkboxes, radio buttons, switches and dropdowns | [DAY-06](https://github.com/SDET-Pearhamesh/Appium-December_2026_Batch/tree/DAY-06) |
| 07 | TestNG annotations, double tap and UiScrollable | [DAY-07](https://github.com/SDET-Pearhamesh/Appium-December_2026_Batch/tree/DAY-07) |
| 08 | Long press, pinch open and pinch close | [DAY-08](https://github.com/SDET-Pearhamesh/Appium-December_2026_Batch/tree/DAY-08) |
| 09 | Scroll, swipe, fling gestures and TestNG priority | [DAY-09](https://github.com/SDET-Pearhamesh/Appium-December_2026_Batch/tree/DAY-09) |
| 10 | App lifecycle, orientation, alerts and drag and drop | [DAY-10](https://github.com/SDET-Pearhamesh/Appium-December_2026_Batch/tree/DAY-10) |
| 11 | Android navigation, keyboard control, key events and app backgrounding | [DAY-11](https://github.com/SDET-Pearhamesh/Appium-December_2026_Batch/tree/DAY-11) |
| 12 | Runtime permissions, toast messages and screenshots | [DAY-12](https://github.com/SDET-Pearhamesh/Appium-December_2026_Batch/tree/DAY-12) |
| 13 | Screen recording, SeekBar/Slider and Day 12 revision | [DAY-13](https://github.com/SDET-Pearhamesh/Appium-December_2026_Batch/tree/DAY-13) |
| 14 | Native app to WEBVIEW context switching, browser content and Fluent Wait | [DAY-14](https://github.com/SDET-Pearhamesh/Appium-December_2026_Batch/tree/DAY-14) |
| 15 | Mobile Chrome, navigation, web locators, XPath, CSS and assertions | [DAY-15](https://github.com/SDET-Pearhamesh/Appium-December_2026_Batch/tree/DAY-15) |
| 16 | File upload/download, clipboard and Android notifications | [DAY-16](https://github.com/SDET-Pearhamesh/Appium-December_2026_Batch/tree/DAY-16) |
| 17 | DOM basics, web locators, XPath syntax, functions, operators and axes | [DAY-17](https://github.com/SDET-Pearhamesh/Appium-December_2026_Batch/tree/DAY-17) |
| 18 | CSS selectors, native Android locators, dynamic elements, UiScrollable, POM and emulator vs real device | [DAY-18](https://github.com/SDET-Pearhamesh/Appium-December_2026_Batch/tree/DAY-18) |

> Each day has its own branch. Open the respective branch to access its code and available reference notes. Content on `main` depends on what has been merged.

## Environment setup

Install Java JDK, IntelliJ IDEA, Maven, Node.js, Appium Server, the UiAutomator2 driver, Android Studio, Android SDK Platform-Tools and Appium Inspector.

### Clone the repository

```bash
git clone https://github.com/SDET-Pearhamesh/Appium-December_2026_Batch.git
cd Appium-December_2026_Batch
```

Open the project in IntelliJ IDEA and allow Maven to download the dependencies from `pom.xml`.

### Start an Android device

Use an emulator or a physical Android device with USB debugging enabled.

```bash
adb devices
```

Example output:

```text
List of devices attached
emulator-5554    device
```

### Start Appium Server

```bash
appium
```

The examples connect to `http://127.0.0.1:4723/`. Keep the Appium server running while executing tests.

### Update device configuration

Device name, Android version and APK path can be different on every computer. Update them in the Java test before running it.

```java
UiAutomator2Options options = new UiAutomator2Options();

options.setPlatformName("Android");
options.setAutomationName("UiAutomator2");
options.setDeviceName("emulator-5554");
options.setPlatformVersion("17");
options.setApp("/path/to/ApiDemos.apk");
```

### Run a test

1. Open `src/test/java/com/demo`.
2. Open the required Java class.
3. Confirm that the device and Appium server are running.
4. Run the class or the TestNG test from IntelliJ IDEA.
5. Observe the actions on the Android device and the TestNG result in the console.

## Project structure

```text
Appium-December_2026_Batch/
├── 01-Day-Wise-Material/
│   └── Day-wise PDF reference material
├── src/test/java/com/demo/
│   └── Appium Java test classes
├── pom.xml
└── README.md
```

## Working with branches

```bash
git fetch origin
git branch -a
git switch DAY-18
```

To return to the main branch:

```bash
git switch main
git pull origin main
```

Save or commit local changes before switching branches.

## Common checks

| Problem | First check |
|---|---|
| Device is not detected | Run `adb devices` and check USB debugging or emulator status |
| Appium connection is refused | Start Appium and verify port `4723` |
| APK is not found | Check the path passed to `options.setApp()` |
| Element is not found | Confirm the screen and inspect the element again |
| Dynamic element is not ready | Use an explicit or Fluent Wait instead of a fixed sleep |
| Scroll target is not visible | Use `UiScrollable` or a suitable scroll gesture |
| Maven imports are red | Reload Maven dependencies in IntelliJ IDEA |

---

<div align="center">

### Learn · Practice · Automate

**Appium + Java | December 2026 Batch**

</div>
