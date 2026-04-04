# 📱 Appium Mobile Automation Engine

A scalable mobile automation testing framework built for Android applications. This framework is
designed focusing on maintainability, thread-safety, and detailed reporting.

## 🛠️ Tech Stack

* **Language:** Java 21
* **Mobile Testing:** Appium 3.2.2 (UiAutomator2)
* **BDD Framework:** Cucumber 7
* **Test Runner:** TestNG
* **Build Tool:** Maven
* **Logging:** Log4j2
* **Reporting:** Allure Reports

## 🏗️ Architecture & Design Patterns

* **Page Object Model (POM):** UI elements and behaviors are separated from test scripts.
* **Component Pattern:** Persistent UI elements are abstracted into their own components to prevent code duplication.
* **ThreadLocal Driver Management:** Ensures thread safety for future parallel test execution.
* **Automatic Server Lifecycle:** Appium server automatically starts and stops via `AppiumDriverLocalService` mapped to
  TestNG Suite hooks.
* **Polymorphic Step Definitions:** Utilizes OOP principles to dynamically assign Page Objects at runtime.

## ⚙️ Prerequisites

Before running this project, ensure you have the following installed:

1. **Java JDK 21**
2. **Maven**
3. **Node.js** and **Appium 3.2.2** (`npm install -g appium`)
4. **Android Studio** (update the `config.properties` to match your emulator name).

### 🚨 Crucial Step: The Target Application

Due to GitHub file size limitations, the `.apk` file is not included in this repository.

1. Download the `android.wdio.native.app.v2.2.0.apk` from
   the [WebDriverIO Native Demo App Releases](https://github.com/webdriverio/native-demo-app/releases).
2. Place the downloaded `.apk` inside the `src/test/resources/app/` folder.

## 🚀 How to Run the Tests

To execute the test suite from the terminal, simply run:

```bash
mvn clean test