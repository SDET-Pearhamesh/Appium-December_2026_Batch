
<div align="center">

# 📱 Appium Automation with Java

### December 2026 Batch | Android | UiAutomator2 | TestNG

![Java](https://img.shields.io/badge/Java-17-F4C7AB?style=for-the-badge&labelColor=30364A)
![Appium](https://img.shields.io/badge/Appium-Mobile_Automation-BED9F5?style=for-the-badge&labelColor=30364A)
![Android](https://img.shields.io/badge/Android-UiAutomator2-BBE7CF?style=for-the-badge&labelColor=30364A)
![TestNG](https://img.shields.io/badge/Testing-TestNG-E4D4F7?style=for-the-badge&labelColor=30364A)

**Learn one concept. Run one example. Build confidence with real Android automation.**

[📚 Course PDFs](./01-Day-Wise-Material) | [💻 Java Tests](./src/test/java/com/demo) | [⚙️ Maven Configuration](./pom.xml)

</div>

---

## 🌟 About This Repository

This repository contains **day-wise reference PDFs** and **hands-on Appium Java automation examples**.

The examples primarily use the **API Demos Android application**, with other applications for specific Android system interactions.

### 🛠️ Technology Stack

| Technology | Purpose |
|---|---|
| ☕ Java | Programming language |
| 📱 Appium | Mobile automation framework |
| 🤖 UiAutomator2 | Android automation driver |
| 🧪 TestNG | Test execution and annotations |
| 📦 Maven | Dependency management |
| 💻 IntelliJ IDEA | Development environment |
| 🔍 Appium Inspector | Inspecting Android UI elements |
| 🔧 ADB | Communication with Android devices |

---

## 📚 Day-Wise Learning Roadmap

| Day | Topics Covered | GitHub Branch |
|:---:|---|:---:|
| 01 | Manual vs Automation Testing, Appium Introduction | [DAY-01](https://github.com/SDET-Pearhamesh/Appium-December_2026_Batch/tree/DAY-01) |
| 02 | Mobile App Types, Android Studio, Emulator, Appium Tools | [DAY-02](https://github.com/SDET-Pearhamesh/Appium-December_2026_Batch/tree/DAY-02) |
| 03 | ADB, UiAutomator2, Locators, GitHub Basics | [DAY-03](https://github.com/SDET-Pearhamesh/Appium-December_2026_Batch/tree/DAY-03) |
| 04 | First Appium Test Using Java and TestNG | [DAY-04](https://github.com/SDET-Pearhamesh/Appium-December_2026_Batch/tree/DAY-04) |
| 05 | Basic Commands, Element States, Waits | [DAY-05](https://github.com/SDET-Pearhamesh/Appium-December_2026_Batch/tree/DAY-05) |
| 06 | Checkboxes, Radio Buttons, Switches, Dropdowns | [DAY-06](https://github.com/SDET-Pearhamesh/Appium-December_2026_Batch/tree/DAY-06) |
| 07 | TestNG Annotations, Double Tap, UiScrollable | [DAY-07](https://github.com/SDET-Pearhamesh/Appium-December_2026_Batch/tree/DAY-07) |
| 08 | Long Press, Pinch Open, Pinch Close | [DAY-08](https://github.com/SDET-Pearhamesh/Appium-December_2026_Batch/tree/DAY-08) |
| 09 | Scroll, Swipe, Fling Gestures, TestNG Priority | [DAY-09](https://github.com/SDET-Pearhamesh/Appium-December_2026_Batch/tree/DAY-09) |
| 10 | App Lifecycle, Screen Orientation, Alerts, Drag and Drop | [DAY-10](https://github.com/SDET-Pearhamesh/Appium-December_2026_Batch/tree/DAY-10) |
| 11 | Android Navigation, Keyboard Control, Key Events, App Backgrounding | [DAY-11](https://github.com/SDET-Pearhamesh/Appium-December_2026_Batch/tree/DAY-11) |
| 12 | Runtime Permissions, Toast Messages, Screenshots | [DAY-12](https://github.com/SDET-Pearhamesh/Appium-December_2026_Batch/tree/DAY-12) |

> 📌 **Note:** Each day has its own Git branch. Open the respective branch to access its code and available reference notes. Content on `main` depends on what has been merged.

---

## 🚀 Environment Setup

### Step 1: Install Required Tools

Make sure the following tools are installed:

- Java JDK
- IntelliJ IDEA
- Maven
- Node.js
- Appium Server
- UiAutomator2 Driver
- Android Studio
- Android SDK Platform-Tools
- Appium Inspector

### Step 2: Clone the Repository

Open IntelliJ IDEA → **Get from VCS**.

Paste this URL:

```bash
https://github.com/SDET-Pearhamesh/Appium-December_2026_Batch.git
```

Open the project and allow Maven to download the dependencies from `pom.xml`.

### Step 3: Start Your Android Device

You can use an Android emulator or a physical Android device with USB debugging enabled.

Check connected devices:

```bash
adb devices
```

Expected example:

```text
List of devices attached
emulator-5554    device
```

### Step 4: Start Appium Server

Open a terminal and run:

```bash
appium
```

Default server address:

```text
http://127.0.0.1:4723/
```

Keep the Appium server running while executing tests.

### Step 5: Configure Your Java Test

Update the device details and APK location according to your computer.

```java
UiAutomator2Options options = new UiAutomator2Options();

options.setPlatformName("Android");
options.setAutomationName("UiAutomator2");
options.setDeviceName("emulator-5554");
options.setPlatformVersion("17");
options.setApp("/path/to/ApiDemos.apk");
```

> ⚠️ Device ID, Android version, and APK path may differ from one computer to another.

### Step 6: Run Automation Tests

1. Open `src/test/java/com/demo`.
2. Select the Java class you want to execute.
3. Click the green **Run** icon in IntelliJ IDEA.
4. Observe the execution on the Android device.
5. Check the TestNG execution results.

---

## 📂 Project Structure

```text
Appium-December_2026_Batch/
│
├── 01-Day-Wise-Material/
│   └── Day-wise PDF reference notes
│
├── src/
│   └── test/
│       └── java/
│           └── com/
│               └── demo/
│                   └── Appium Java test classes
│
├── pom.xml
│
└── README.md
```

---

## 🌿 GitHub Branches

Every day's code is maintained in a separate branch.

### Check Available Branches

```bash
git branch -a
```

### Switch to a Particular Day

Example: Day 12

```bash
git fetch origin
git switch DAY-12
```

### Get Latest Updates from Main

```bash
git switch main
git pull origin main
```

> 💡 Save or commit your local changes before switching branches. Avoid pushing directly to `main` unless instructed.

---

## 🛠️ Common Issues and Solutions

| Issue | Possible Solution |
|---|---|
| 📱 Device not detected | Run `adb devices` and check emulator / USB debugging |
| 🔌 Appium connection refused | Start Appium server and verify port `4723` |
| 📁 APK not found | Verify the path passed to `options.setApp()` |
| ☕ Java import errors | Reload Maven dependencies |
| 🔎 Element not found | Inspect the element using Appium Inspector |
| ⏳ Timeout exception | Verify the screen, locator, and wait condition |
| 🔐 Permission popup missing | Check app permissions and reset capabilities |
| 💻 Tests not running | Verify TestNG, JDK, Maven, and device configuration |

---

## 🎯 Learning Approach

- 📖 Read the day-wise PDF reference notes.
- 💻 Understand the Java code.
- 📱 Execute tests on an Android device.
- 🔍 Explore elements using Appium Inspector.
- 🧪 Experiment with different locators and commands.
- 🚀 Practice automation concepts regularly.

---

<div align="center">

### 🚀 Learn • Practice • Automate

**Appium + Java | December 2026 Batch**

</div>
