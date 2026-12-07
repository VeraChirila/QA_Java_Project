# Appium Android UI Tests
# My Moldcell Android UI Tests

Automated tests for unauthenticated functionality in the **my moldcell** Android application. The project also contains a Selenium browser test.

## Automated scenarios

The tagged Android scenarios currently cover:

- Key elements on the login screen.
- The validation message shown when password recovery is submitted with an empty username.

The scenarios run independently. A new Appium session is created and closed for each scenario. The registration feature is a draft and is not included in the Appium test runner.

## Test environment

Project versions configured in `pom.xml`:

- Java 21
- Selenium Java 4.38.0
- Appium Java Client 10.0.0
- Cucumber 7.30.0
- JUnit Platform 1.14.0
- Maven

Android UI automation additionally requires an Appium Server, the UiAutomator2 driver, Android SDK/ADB, and a connected Android device or emulator. The device name defaults to `Samsung Galaxy S21` and can be overridden when running tests.

> This repository targets Java 21 (`maven.compiler.release`). Java 17 is not sufficient to compile the project as currently configured. Maven Wrapper scripts are not included, so use an installed Maven executable (`mvn`).

## Prerequisites

Before running Android tests:

1. Install JDK 21 and Maven.
2. Install Node.js, Appium, and its UiAutomator2 driver:

   ```cmd
   npm install --global appium
   appium driver install uiautomator2
   ```

3. Install the Android SDK and enable USB debugging on the device.
4. Install the my moldcell application from Google Play. Its package ID must be `md.moldcell.selfservice`.
5. Unlock the device, approve the USB debugging prompt, and verify the ADB connection:

   ```cmd
   adb devices
   ```

   The device status must be `device`, not `offline` or `unauthorized`.

   Verify that the application is installed:

   ```cmd
   adb shell pm list packages | findstr md.moldcell.selfservice
   ```

## Running Android tests on Windows

In the first Command Prompt window, set the Android SDK environment and start Appium:

```cmd
set ANDROID_HOME=%LOCALAPPDATA%\Android\Sdk
set ANDROID_SDK_ROOT=%ANDROID_HOME%
set PATH=%ANDROID_HOME%\platform-tools;%PATH%
appium --address 127.0.0.1 --port 4723
```

Keep the Appium server running. In a second Command Prompt window, navigate to the project root and run the Appium scenarios:

```cmd
cd /d C:\path\to\QA_Java_Project
mvn -Dtest=AppiumRunnerTest "-Ddevice.name=Samsung Galaxy S21" test
```

Replace the device name with the model reported by ADB if necessary. The default Appium server URL is `http://127.0.0.1:4723`; override it with `-Dappium.server.url=http://HOST:PORT`.

The Appium process must inherit `ANDROID_HOME` or `ANDROID_SDK_ROOT`. Some Android devices may also require allowing USB installs and granting Appium Settings the permissions required by UiAutomator2.

The Appium runner selects scenarios tagged `@runAppiumTests`. The feature file also labels scenarios `@positiveTest` and `@negativeTest`. To filter by one of those tags:

```cmd
mvn -Dtest=AppiumRunnerTest "-Dcucumber.filter.tags=@positiveTest" test
mvn -Dtest=AppiumRunnerTest "-Dcucumber.filter.tags=@negativeTest" test
```

## Running the Selenium browser test

The browser defaults to Chrome. Choose `chrome`, `firefox`, or `edge` with `qa.browser`; headless mode is optional:

```cmd
mvn -Dtest=DriverFactoryTest -Dqa.browser=chrome -Dqa.headless=true test
```

The browser test opens `https://automationexercise.com/`.

## Test design

- Feature files describe behavior using Gherkin.
- Page Objects contain Android locators and interactions.
- Explicit waits are used instead of fixed pauses.
- Assertions include readable failure messages.
- Test steps are logged automatically.
- Failure screenshots are attached to the scenario and saved under `target/screenshots/`.
- The app is terminated and the Appium session is closed after each scenario.
- No personal phone numbers, passwords, or other sensitive data are stored in the project.

## Limitations

- The application must already be installed from Google Play.
- First-launch permissions and language selection should be completed before testing.
- `noReset=true` preserves app state, including language and accepted permissions.
- Automated coverage is limited to functionality available without authorization.
- Tests do not perform payments, tariff changes, paid service activation, or other subscriber-account operations.
- The password-recovery scenario currently expects the Romanian text `Nu ai introdus parola.`. If the application displays a different language (for example, Russian), update the expected text or set the app language before running that scenario.

## Test results

Generated files are written under `target/`:

- `cucumber-report.html` — Cucumber HTML report
- `cucumber-report.json` — Cucumber JSON report
- `logs/test-execution.log` — execution log with step statuses
- `surefire-reports/` — Maven Surefire results
- `screenshots/` — screenshots captured when an Appium scenario fails

