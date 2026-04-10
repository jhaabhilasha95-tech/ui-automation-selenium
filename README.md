# Lead Manager — UI automation (Selenium + TestNG)

**Objective:** automate **Login → Create Lead → List Lead** and assert the new lead appears on the list. Implemented as `verifyLoginCreateLeadAndListShowsLead` in `LeadManagementTest` using page objects (`LoginPage` → `CreateLeadPage` → `LeadsListPage`).

---

## Tools and frameworks used

| Tool / framework | Purpose | Version |
|------------------|---------|---------|
| Java | Language | 11 (`pom.xml`) |
| Maven | Build and test execution | 3.6+ |
| Selenium WebDriver | Browser automation | 4.21.0 |
| WebDriverManager | ChromeDriver resolution | 5.8.0 |
| TestNG | Tests, suite XML, listeners | 7.9.0 |
| ExtentReports | HTML test report | 5.1.1 |
| SLF4J + slf4j-simple | Logging | 2.0.13 |

**Browser:** **Google Chrome** only. WebDriverManager fetches a compatible ChromeDriver on first run (requires network).

---

## Setup instructions

Install and verify the following on your machine.

### 1. JDK 11 or newer

| OS | Example |
|----|---------|
| **macOS** | [Eclipse Temurin 11](https://adoptium.net/), or `brew install openjdk@11` and configure `PATH` per Homebrew’s instructions |
| **Windows** | [Temurin 11](https://adoptium.net/) or `winget install Microsoft.OpenJDK.11` |
| **Linux** (Debian/Ubuntu) | `sudo apt update && sudo apt install openjdk-11-jdk` |

```bash
java -version
```

Expect **11** or higher.

### 2. Maven 3.6+

| OS | Example |
|----|---------|
| **macOS** | `brew install maven` |
| **Windows** | [Maven download](https://maven.apache.org/download.cgi) + add `bin` to `PATH`, or `choco install maven` |
| **Linux** | `sudo apt install maven` |

```bash
mvn -version
```

### 3. Google Chrome (stable)

Install [Chrome](https://www.google.com/chrome/). Keep it reasonably current so the driver version matches.

### 4. Application configuration (optional)

Edit **`src/test/resources/config.properties`** so `base.url`, credentials, and timeouts match the environment you test against.

---

## How to execute automated tests

From **`selenium-java/`** (directory containing `pom.xml`):

```bash
mvn clean test
```

This runs the TestNG suite defined in **`src/test/resources/testng.xml`**.

**If `maven-settings.xml` is not applied automatically** (no `.mvn/maven.config`):

```bash
mvn -gs maven-settings.xml -s maven-settings.xml clean test
```

**If `~/.m2` has corrupt dependencies:**

```bash
mvn -Dmaven.repo.local="$(pwd)/.m2-local" clean test
```

### Reports and outputs

| Output | Location |
|--------|----------|
| Extent HTML report | `TestReport/report.html` |
| Failure screenshots | `TestReport/screenshots/` |
| Surefire | `target/surefire-reports/` |

---

## Framework overview

This module uses a **Page Object Model**: **`pages/`** hold locators and actions; **`tests/`** describe scenarios.

| Layer | Responsibility |
|-------|----------------|
| **Base test** (`base/BaseTest`) | WebDriver per test, navigation entry, shared setup/teardown |
| **Page objects** (`pages/`) | UI interactions; extend `BasePage` |
| **Data** (`model/`, `constants/`) | Form models and fixtures |
| **Infrastructure** (`utils/`) | Config, `DriverFactory` / WebDriverManager, waits, screenshots, Extent |
| **Orchestration** | TestNG + **`TestListener`** (Extent + screenshots on failure) |

**Flow:** Maven Surefire → TestNG → listener initiates report → test obtains driver → pages run steps → listener records result → `TestReport/`.

---

## Project architecture

```
selenium-java/
├── pom.xml
├── maven-settings.xml
├── .mvn/maven.config
└── src/test/
    ├── java/com/leadmanager/
    │   ├── base/       BaseTest
    │   ├── tests/      LeadManagementTest, TestListener
    │   ├── pages/      LoginPage, LeadsListPage, CreateLeadPage, BasePage
    │   ├── model/      LeadData
    │   ├── constants/  LeadTestData
    │   └── utils/      ConfigLoader, DriverFactory, DriverHolder, WaitUtils,
    │                   ScreenshotUtils, ExtentReportManager
    └── resources/
        ├── testng.xml
        ├── config.properties
        └── simpleLogger.properties
```
