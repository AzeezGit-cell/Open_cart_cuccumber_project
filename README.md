# OpenCart Cucumber Automation Framework

A full BDD rewrite of the original TestNG-only OpenCart automation project.
Every TC00X class has been converted to a `.feature` file; every logic block
lives in a step-definition class; PicoContainer handles dependency injection
so the WebDriver flows cleanly between steps and Hooks.

---

## Project Structure

```
opencart-cucumber/
├── src/test/
│   ├── java/
│   │   ├── test_base/
│   │   │   ├── Base_Class.java          # Driver init, utilities (mirrors original Base_class)
│   │   │   └── ScenarioContext.java     # DI container shared across step classes
│   │   ├── page_objects/
│   │   │   ├── Base_Page.java
│   │   │   ├── Home_Page.java
│   │   │   ├── Account_Registration_Page.java
│   │   │   ├── Login_Page.java
│   │   │   └── My_Account_Page.java
│   │   ├── step_definitions/
│   │   │   ├── AccountRegistrationSteps.java   # TC001
│   │   │   └── LoginSteps.java                 # TC002 + TC003
│   │   ├── hooks/
│   │   │   └── Hooks.java               # @Before / @After (replaces @BeforeMethod/@AfterMethod)
│   │   ├── runners/
│   │   │   ├── TestRunner.java          # All tests
│   │   │   ├── RegressionRunner.java    # @regression tag only
│   │   │   └── SmokeRunner.java         # @smoke tag only
│   │   └── utilities/
│   │       └── ExcelUtility.java        # Unchanged
│   └── resources/
│       ├── features/
│       │   ├── AccountRegistration.feature   # TC001
│       │   ├── Login.feature                 # TC002
│       │   └── LoginDDT.feature              # TC003 — Scenario Outline
│       ├── config.properties
│       ├── extent.properties            # ExtentReports Cucumber adapter config
│       └── log4j2.xml
├── testng.xml          # Default (all)
├── regression.xml
├── smoke.xml
├── grid-docker.xml     # Parallel cross-browser on Docker Grid
├── docker-compose.yml
└── pom.xml
```

---

## Key Differences from Original TestNG Project

| Original (TestNG)                           | This project (Cucumber + TestNG)                         |
|---------------------------------------------|----------------------------------------------------------|
| `@BeforeMethod` / `@AfterMethod` in Base    | `@Before` / `@After` in `Hooks.java`                    |
| `@Parameters({browser, os})` in XML         | Read from `config.properties` or `-Dbrowser=` system prop|
| `@DataProvider` in DataProviders class      | `Scenario Outline` + `Examples` table in `.feature`     |
| Test logic in `TC00X` classes               | Step definitions in `step_definitions/` package          |
| `ExtentListener` (ITestListener)            | `extentreports-cucumber7-adapter` via `extent.properties`|
| Groups via TestNG `@Test(groups=…)`         | Cucumber `@tags` on Feature / Scenario                   |
| Shared state via inheritance                | PicoContainer DI via `ScenarioContext`                   |

---

## Running Tests

### Local — all tests
```bash
mvn test
```

### By tag
```bash
mvn test -Dcucumber.filter.tags="@smoke"
mvn test -Dcucumber.filter.tags="@regression"
mvn test -Dcucumber.filter.tags="@datadriven"
```

### Override browser / OS
```bash
mvn test -Dbrowser=firefox -Dos=windows
```

### Docker Grid
```bash
# 1. Start containers
docker compose up -d

# 2. Run tests against the grid
# (set execution_env=remote, grid_type=docker, hub_url=http://192.168.x.x:4444/ in config.properties)
mvn test -PdockerGrid    # or run grid-docker.xml via IDE
```

---

## Reports

| Type            | Location                            |
|-----------------|-------------------------------------|
| Extent HTML     | `reports/ExtentReport.html`         |
| Cucumber HTML   | `reports/cucumber-html-report.html` |
| Cucumber JSON   | `reports/cucumber-json-report.json` |
| Log4j log       | `logs/automation.log`               |
| Screenshots     | `screenshots/`                      |
