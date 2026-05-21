# HomeWork — UI + API automation framework

A test automation project built in IntelliJ IDEA following the framework design pattern Page Object Model + Fluent API + Assertion classes +
Browser Factory + Configuration Provider.

## Tech stack
- **Java 11** (Java 1.8+ is the minimum requirement)
- **Selenium 4.14.0** (3.141.59+ is the minimum requirement)
- **JUnit 5** for test execution
- **OkHttp 3/4** and **Apache HttpClient** for REST API calls
- **SLF4J + Log4j 2** for logging
- **Jackson Databind** for JSON parsing
- **WebDriverManager** for driver binaries
- **Maven** for build / dependency management

## Project layout

```
HomeWork/
├── pom.xml
├── README.md
└── src/test/
    ├── java/
    │   ├── base/                       # BasePage, AbstractAssertion, SeleniumUtils
    │   ├── model/                      # POJOs (Credential, User)
    │   ├── stepDefinitions/            # AbstractTest (driver lifecycle)
    │   ├── utils/                      # JsonUtils, RestClient, OkHttp / Apache impls
    │   └── utilsBrowser/
    │       ├── browserSetting/         # Browser, BrowserFactory, ChromeSettings, ...
    │       └── configuration/          # Configuration, ConfigurationProvider
    ├── homeworkAutomation/
    │   ├── sauceDemo/
    │   │   ├── objectRepository/       # SauceLoginPage, InventoryPage, CartPage, ...
    │   │   ├── assertion/              # *Assertion classes
    │   │   └── stepDefinitions/        # PurchaseFlowTest (Case 1), ErrorAndFooterTest (Case 2)
    │   ├── richEditor/                 # Case 3
    │   ├── guru99/                     # Case 4
    │   └── api/                        # Case 5
    └── resources/
        ├── credential.json             # Credentials parsed at runtime (Case 1)
        ├── config/qa.properties        # URLs / env config
        └── log4j2.xml                  # Logging config
```

## Open in IntelliJ
1. **File → New → Project from Existing Sources…** → choose `HomeWork/pom.xml`
2. Pick **Import as Maven project**
3. Set Project SDK to **Java 11** (or any 1.8+)
4. Wait for Maven to download dependencies

The folders `src/test/java` and `src/test/homeworkAutomation` are added as test sources
through `build-helper-maven-plugin` — IntelliJ will pick them up automatically.

## Running the tests

### From IntelliJ
Right-click any test class under `src/test/homeworkAutomation/.../stepDefinitions/` and
choose **Run**.

### From Maven (PowerShell)
```powershell
# Default (chrome / qa)
mvn -q test

# Run a single class
mvn -q test "-Dtest=PurchaseFlowTest"
mvn -q test "-Dtest=ErrorAndFooterTest"
mvn -q test "-Dtest=RichTextEditorTest"
mvn -q test "-Dtest=IFrameAndTabTest"
mvn -q test "-Dtest=UsersApiTest"

# Override browser / environment
mvn -q test "-Dbrowser=firefox" "-Denvironment=qa"
```

## Test coverage

| # | Case                                | Test class            |
|---|-------------------------------------|-----------------------|
| 1 | SauceDemo purchase flow             | `PurchaseFlowTest`    |
| 2 | SauceDemo error msg + footer        | `ErrorAndFooterTest`  |
| 3 | Rich Text Editor (bold + underline) | `RichTextEditorTest`  |
| 4 | iFrame and tab handling (Guru99)    | `IFrameAndTabTest`    |
| 5 | REST API testing (jsonplaceholder)  | `UsersApiTest`        |
