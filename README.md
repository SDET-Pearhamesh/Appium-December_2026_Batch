
# 📱 Appium + Java — December 2026 Batch

Welcome to our Mobile Automation Training Repository!

This repository contains everything we learn during our Appium + Java training, including:

- Day-wise PDF learning materials
- Java automation test cases
- Maven project configuration
- TestNG test execution
- Practical examples and exercises

**Our goal:** Learn mobile automation step by step, starting from the basics and gradually building a complete automation framework.

---

## 📚 1. Day-Wise Learning Materials

All PDFs are available inside the `01-Day-Wise-Material` folder.

| Day | Topics Covered |
|-----|----------------|
| Day 01 | Manual Testing, Automation Testing, Introduction to Appium |
| Day 02 | Mobile App Types, Android Studio, Xcode, Appium Inspector, Capabilities |
| Day 03 | ADB, UiAutomator2, Android Locators, GitHub and Jenkins |
| Day 04 | First Appium Java Test, Important Technical Definitions |

**Folder:** [01-Day-Wise-Material](./01-Day-Wise-Material/)

New learning materials and automation code will be added as the course progresses.

---

## 🛠️ 2. Technologies Used

| Technology | Purpose |
|------------|---------|
| Java | Programming language used to write automation tests |
| Maven | Manages project dependencies and builds |
| TestNG | Framework used to organize and execute tests |
| Appium | Automates mobile applications |
| UiAutomator2 | Android automation driver |
| Android Studio | Creates and manages Android emulators |
| Appium Inspector | Helps identify mobile application elements |
| IntelliJ IDEA | IDE used to write and execute Java code |
| Git & GitHub | Manage, store and share our project |

### Current Project Dependencies

Our existing `pom.xml` uses:

- Java compiler version: `17`
- Appium Java Client: `8.3.0`
- Selenium Java: `4.8.3`
- TestNG: `7.8.0`

Please do not change these dependency versions without discussing them with the trainer.

---

## 💻 3. Prerequisites

Before running the automation project, make sure the following tools are installed:

1. Java JDK
2. IntelliJ IDEA
3. Node.js and npm
4. Appium Server
5. UiAutomator2 Driver
6. Android Studio
7. Android Emulator
8. Git

Refer to the installation guide provided during training if any tool is missing.

### Verify Java Installation

Open Terminal or Command Prompt.

```bash
java -version
```

### Verify Node.js and npm

```bash
node -v
npm -v
```

### Verify Appium Installation

```bash
appium -v
```

### Check Installed Appium Drivers

```bash
appium driver list --installed
```

If UiAutomator2 is not installed, run:

```bash
appium driver install uiautomator2
```

**Note:** Appium Server and its drivers must be compatible with the Appium Java Client used in this project.

---

## 📥 4. Clone the GitHub Repository

This repository is private. Make sure you have received access from your trainer.

### Method 1 — Using IntelliJ IDEA

1. Open IntelliJ IDEA.
2. Select **Get from VCS**.
3. Enter the repository URL:

```text
https://github.com/SDET-Pearhamesh/Appium-December_2026_Batch.git
```

4. Click **Clone**.
5. Open the downloaded project.
6. IntelliJ should recognize the Maven `pom.xml` file.
7. Allow Maven to download the project dependencies.

### Method 2 — Using Git Commands

Open Terminal or Command Prompt.

```bash
git clone https://github.com/SDET-Pearhamesh/Appium-December_2026_Batch.git
```

Move into the project:

```bash
cd Appium-December_2026_Batch
```

Then open the project folder in IntelliJ IDEA.

---

## 📂 5. Project Structure

```text
Appium-December_2026_Batch/
│
├── 01-Day-Wise-Material/
│   ├── Appium_Day_01.pdf
│   ├── Appium_Day_02.pdf
│   ├── Appium_Day_03.pdf
│   └── Appium_Day_04.pdf
│
├── src/
│   └── test/
│       ├── java/
│       │   └── com/demo/
│       │       └── simpleTest.java
│       │
│       └── resources/
│           └── testng.xml
│
├── pom.xml
├── README.md
└── .gitignore
```

### Important Files

| File / Folder | Purpose |
|---------------|---------|
| `01-Day-Wise-Material` | Contains the daily PDF notes |
| `src/test/java` | Contains our Java automation test cases |
| `simpleTest.java` | Our first Appium automation test |
| `pom.xml` | Contains Maven dependencies and build configuration |
| `testng.xml` | TestNG suite configuration |
| `.gitignore` | Prevents unnecessary local files from being uploaded |
| `README.md` | Project instructions and learning guide |

Additional Java classes and folders may be added in future sessions.

---

## 📱 6. Start Your Android Emulator

Before executing any Appium test, start your Android emulator.

### Step 1

Open **Android Studio**.

### Step 2

Navigate to **Device Manager**.

### Step 3

Start your configured Android Virtual Device.

### Step 4

Verify that your emulator is connected.

```bash
adb devices
```

Example output:

```text
List of devices attached
emulator-5554    device
```

The device identifier may be different on your computer.

---

## ⚙️ 7. Start Appium Server

Open a new Terminal or Command Prompt window.

Run:

```bash
appium
```

The Appium Server should start successfully.

Default local address:

```text
http://127.0.0.1:4723/
```

Keep this terminal running while executing automation tests.

To stop Appium Server, press:

```text
CTRL + C
```

---

## 📝 8. Update Your Device Capabilities

Open the following file in IntelliJ:

```text
src/test/java/com/demo/simpleTest.java
```

Before running the test, update the capabilities based on your own device and application.

### Device Name

```java
options.setDeviceName("emulator-5554");
```

### Android Version

```java
options.setPlatformVersion("17");
```

Replace `17` with the Android version installed on your emulator.

For a basic local test, this capability may also be omitted when it is not required.

### Application Path

```java
options.setApp("C:/Users/Student/Downloads/ApiDemos.apk");
```

Change this path to the actual location of the APK on your computer.

For macOS, the path may look like:

```java
options.setApp("/Users/Student/Downloads/ApiDemos.apk");
```

### Device Identifier

When selecting a specific connected device, use its actual UDID.

```java
options.setUdid("emulator-5554");
```

You can find the identifier using:

```bash
adb devices
```

**Important:** Do not copy the trainer's personal file paths or device settings. Every student must update these values according to their own computer.

---

## ▶️ 9. Run Your First Appium Automation Test

Before execution, confirm:

- Android emulator is running.
- Appium Server is running.
- UiAutomator2 Driver is installed.
- Maven dependencies are loaded.
- APK file path is correct.
- Device capabilities match your emulator.

### Execute the Test

1. Open IntelliJ IDEA.
2. Navigate to `simpleTest.java`.
3. Find the method annotated with `@Test`.
4. Click the green **Run** button.
5. Select **Run**.

### Expected Result

The automation should:

1. Connect to Appium Server.
2. Connect to the Android emulator.
3. Install or launch the API Demos application.
4. Find the **Views** element using its Accessibility ID.
5. Click the **Views** element.

If execution succeeds without an exception, TestNG should show the test as passed.

**Note:** We have not added assertions yet. We will learn how to validate expected results in upcoming sessions.

For now, run `simpleTest.java` directly through IntelliJ. We will learn TestNG XML suite execution separately.

---

## 🔄 10. Get the Latest Code and Notes

After every class, new PDFs or automation code may be added to GitHub.

To get the latest changes, open Terminal inside your project.

Switch to the main branch:

```bash
git switch main
```

Download the latest changes:

```bash
git pull origin main
```

Alternatively, use IntelliJ IDEA's Git Pull option.

**Important:** If you have made local changes, save or commit them before pulling new changes to avoid conflicts.

Students should not push directly to the `main` branch.

---

## 🧰 11. Common Issues and Solutions

| Problem | What to Check |
|---------|---------------|
| Java not recognized | Java installation, JAVA_HOME and PATH |
| Appium command not recognized | Node.js and npm setup |
| ADB command not recognized | Android SDK Platform-Tools and PATH |
| Emulator not detected | Start emulator and run `adb devices` |
| AndroidDriver import error | Reload Maven dependencies |
| Connection refused | Check whether Appium Server is running |
| APK file not found | Correct the application file path |
| Element not found | Check locator using Appium Inspector |
| Maven dependency error | Check network, pom.xml and Maven reload |

---

## 🤝 12. Learning Together

This repository is created to help everyone learn Appium automation through practical examples.

If you successfully complete the installation or execute the test, please help classmates who are facing difficulties.

If an issue still remains, share the error message or screenshot with the trainer.

**Remember: You do not need to understand everything on the first day. Learn one concept, practise it, and then move to the next.**

Happy Learning! 🚀
