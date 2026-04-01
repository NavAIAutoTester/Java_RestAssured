# java_restassured

Maven project (**groupId** `navaneeth`, **artifactId** `java_restassured`, **version** `1.0-SNAPSHOT`) generated from `maven-archetype-quickstart`, extended with **RestAssured**, **Cucumber**, and **JUnit 5**.

Sample tests call the public mock API **[JSONPlaceholder](https://jsonplaceholder.typicode.com/)** (HTTPS). All examples use that host so tests behave consistently behind corporate proxies when the JVM trusts the same CAs as your browser.

## Requirements

- JDK **21+**
- Maven **3.8+**

## Project layout

| Path | Purpose |
|------|---------|
| `src/main/java/navaneeth/App.java` | Default archetype entry class |
| `src/test/java/navaneeth/runners/ApiCucumberSuiteTest.java` | **JUnit Platform + Cucumber** suite (default `mvn test`) |
| `src/test/java/navaneeth/runners/CucumberJUnit4Runner.java` | **JUnit 4 `@RunWith(Cucumber.class)`** (run explicitly) |
| `src/test/java/navaneeth/junit/RestAssuredPlainJUnitTest.java` | **Plain JUnit 5** RestAssured tests (no Gherkin) |
| `src/test/java/navaneeth/stepdefs/CommonApiSteps.java` | Step definitions mapping Gherkin to RestAssured |
| `src/test/java/navaneeth/stepdefs/Hooks.java` | `@Before` / `@After` hooks |
| `src/test/java/navaneeth/support/ApiWorld.java` | Shared scenario state (PicoContainer) |
| `src/test/resources/features/*.feature` | Gherkin feature files |

## Commands (CLI)

```text
# Compile and run all default tests (JUnit 5 plain tests + Cucumber suite)
mvn clean test

# Run only the plain JUnit class
mvn test -Dtest=RestAssuredPlainJUnitTest

# Run only the Cucumber JUnit Platform suite
mvn test -Dtest=ApiCucumberSuiteTest

# Run the JUnit 4 Cucumber runner (not included in default Surefire includes by class name)
mvn test -Dtest=CucumberJUnit4Runner

# Filter Cucumber scenarios by tag (overrides suite default for this run)
mvn test -Dtest=ApiCucumberSuiteTest -Dcucumber.filter.tags=@smoke

# Include work-in-progress scenarios (suite default excludes @wip)
mvn test -Dtest=ApiCucumberSuiteTest -Dcucumber.filter.tags=
```

## Reports

After `mvn test`, Cucumber plugins write:

- **HTML**: `target/cucumber-reports/cucumber.html`
- **JSON**: `target/cucumber-reports/cucumber.json`
- **JUnit XML**: `target/cucumber-reports/cucumber-junit.xml`

The JUnit 4 runner writes under `target/cucumber-reports/junit4/`.

Open the HTML file in a browser to review scenarios, steps, and failures.

## Documentation

See **[docs/CUCUMBER_REST_ASSURED_GUIDE.md](docs/CUCUMBER_REST_ASSURED_GUIDE.md)** for:

- Gherkin keywords and how they map to steps
- How Cucumber integrates with RestAssured in this project
- JUnit Platform vs JUnit 4 runner
- Tags, hooks, and reporting
- Ideas for extending tests (other mock APIs, WireMock, etc.)

## License

Example project; use and modify as needed for your organization.
