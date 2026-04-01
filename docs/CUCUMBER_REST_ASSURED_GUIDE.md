# Cucumber with RestAssured in Java — guide

This document explains how **Cucumber** (BDD in Gherkin) and **RestAssured** (HTTP API testing) work together in the `java_restassured` project, and how this repo wires **JUnit 5**, **JUnit Platform**, **reports**, and **CLI** execution.

---

## 1. Why Cucumber + RestAssured?

- **Cucumber** lets you express examples as **readable scenarios** in `.feature` files (Given / When / Then). Stakeholders can review them; automation engineers implement **step definitions** in Java.
- **RestAssured** provides a **fluent API** for HTTP: base URI, path/query parameters, headers, JSON bodies, status codes, JSON path assertions, and response time.

Together: scenarios stay in plain language; **Java glue code** performs real HTTP calls and assertions.

---

## 2. Gherkin building blocks (keywords)

| Keyword | Role |
|--------|------|
| `Feature` | Describes a capability under test; optional free-text narrative. |
| `Rule` | (Gherkin 6+) Groups related behavior; contains `Example` blocks. |
| `Background` | Steps that run **before each** `Scenario` in that feature (e.g. set base URL). |
| `Scenario` | Single test case: concrete steps. |
| `Scenario Outline` | Template with placeholders (`<name>`) filled from an `Examples` table (data-driven). |
| `Examples` | Rows of data for a `Scenario Outline`. |
| `Given` | Preconditions (often “configure base URL”, “set headers”). |
| `When` | Action (often “send GET/POST …”). |
| `Then` | Expected outcome (status code, JSON field, etc.). |
| `And` / `But` | Continuation of the previous step type ( readability only; same step patterns). |
| `"""` DocString | Multi-line string (often JSON body) attached to a step. |
| DataTable | Tabular data under a step (parsed as `io.cucumber.datatable.DataTable` in Java). |
| `@tags` | Labels like `@smoke`, `@regression`, `@wip` for filtering. |

**Example (conceptual):**

```gherkin
Feature: Posts API

  Background:
    Given the JSONPlaceholder API base URL is configured

  Scenario: Read post 1
    When I send GET "/posts/1"
    Then the response status should be 200
```

---

## 3. How execution flows in this project

1. **JUnit Platform** starts the suite class `ApiCucumberSuiteTest` (`@Suite`, `@IncludeEngines("cucumber")`).
2. Cucumber loads **feature files** from `src/test/resources/features/`.
3. **Glue** packages are `navaneeth.support` and `navaneeth.stepdefs` (see `@ConfigurationParameter` on the suite class).
4. **`cucumber-picocontainer`** creates **`ApiWorld`** (shared state) and injects it into step classes and `Hooks` via constructors.
5. For each scenario, **Hooks** run (`@Before` / `@After`), then steps call **RestAssured** using `ApiWorld.requestSpec` / `ApiWorld.response`.

---

## 4. RestAssured patterns used here

Typical usage in step definitions:

- **Base URI**: `given().baseUri("https://jsonplaceholder.typicode.com")`
- **Path parameters**: `.pathParam("id", 7).get("/posts/{id}")`
- **Query parameters**: `.queryParam("postId", 1).get("/comments")`
- **JSON body**: `.contentType(JSON).body(json).post("/posts")`
- **Assertions**: `.then().statusCode(200).body("userId", equalTo(1))`
- **Response time**: `.then().time(lessThan(15000L), TimeUnit.MILLISECONDS)`
- **Root body text**: `.then().body(containsString("sunt"))`

Centralized constants live in `navaneeth.support.ApiEndpoints` (JSONPlaceholder base URL).

---

## 5. Two ways to run Cucumber tests

### 5.1 JUnit Platform (recommended, default `mvn test`)

Class: `navaneeth.runners.ApiCucumberSuiteTest`

- Uses **`@Suite`** + **`cucumber-junit-platform-engine`**.
- Plugins (HTML, JSON, JUnit XML) are set via `PLUGIN_PROPERTY_NAME`.
- Default **tag expression** excludes `@wip` scenarios (`FILTER_TAGS_PROPERTY_NAME` = `not @wip`).

### 5.2 JUnit 4 runner (legacy style)

Class: `navaneeth.runners.CucumberJUnit4Runner`

- Uses **`@RunWith(Cucumber.class)`** and **`@CucumberOptions`**.
- The class name does **not** end with `Test`, so it is **not** picked up by Surefire by default; run explicitly:

```text
mvn test -Dtest=CucumberJUnit4Runner
```

Use this to show teams the classic JUnit 4 integration pattern alongside JUnit 5.

---

## 6. Plain JUnit 5 tests (no Cucumber)

Class: `navaneeth.junit.RestAssuredPlainJUnitTest`

- Same RestAssured calls as in features, but **without** Gherkin.
- Useful for **quick checks**, **debugging**, or **comparing** BDD vs. code-first style.

---

## 7. Reports

Configured plugins on `ApiCucumberSuiteTest` include:

- `pretty` — console output during test runs.
- `html:target/cucumber-reports/cucumber.html` — browse in a browser.
- `json:target/cucumber-reports/cucumber.json` — for CI dashboards or custom processors.
- `junit:target/cucumber-reports/cucumber-junit.xml` — JUnit-style XML for tools that consume Surefire/JUnit XML.

After a run, open **`target/cucumber-reports/cucumber.html`**.

---

## 8. Tags and filtering

- **`@smoke`** on a feature or scenario marks fast smoke coverage (you can run only these with `-Dcucumber.filter.tags=@smoke`).
- **`@wip`** marks work-in-progress; the default suite uses **`not @wip`** so broken scenarios do not fail CI until ready.
- Override on the CLI, for example:

```text
mvn test -Dtest=ApiCucumberSuiteTest -Dcucumber.filter.tags=@smoke
mvn test -Dtest=ApiCucumberSuiteTest -Dcucumber.filter.tags=@regression and not @wip
```

---

## 9. Hooks (`Hooks.java`)

- **`@Before`**: Enables RestAssured logging on validation failure; resets `ApiWorld` between scenarios.
- **`@After`**: On failure, **embeds** the last response body into the Cucumber report for debugging.

---

## 10. Network and SSL

- Examples use **HTTPS** against **JSONPlaceholder**. If your environment uses a **corporate proxy** or a **custom trust store**, you may need to import your CA or configure the JVM (`javax.net.ssl.trustStore`). If a host fails with **PKIX** errors, prefer APIs whose certificates your JVM already trusts, or run against a **local mock** (WireMock, MockWebServer).

---

## 11. Extending the project

1. **New scenarios**: Add `.feature` files under `src/test/resources/features/`.
2. **New steps**: Add methods in `CommonApiSteps` or new classes under `navaneeth.stepdefs` (keep glue package in the suite).
3. **Shared state**: Add fields or helpers to `ApiWorld` as scenarios grow.
4. **Other APIs**: Duplicate the “base URL is configured” pattern for another base URI; keep secrets out of Git (use env vars or Maven profiles).
5. **Parallel runs**: For parallel Cucumber execution, review Cucumber + JUnit Platform parallel settings and ensure **thread-safe** state (avoid static mutable shared state).

---

## 12. Reference: feature files in this repo

| File | Topics |
|------|--------|
| `01_jsonplaceholder_get.feature` | GET, path params, response time |
| `02_jsonplaceholder_write.feature` | POST, PUT, PATCH, DELETE, DocString JSON |
| `03_scenario_outline.feature` | Scenario Outline + Examples |
| `04_background_and_datatable.feature` | Background, DataTable query params |
| `05_rules_and_examples.feature` | Rule + Example (Gherkin 6+) |
| `06_jsonplaceholder_users.feature` | User JSON, list size |
| `07_response_body_text.feature` | Substring assertion on body |
| `08_wip_and_tags.feature` | `@wip` skipped by default |

---

## 13. Further reading

- [Cucumber JVM documentation](https://github.com/cucumber/cucumber-jvm)
- [RestAssured documentation](https://rest-assured.io/)
- [JSONPlaceholder](https://jsonplaceholder.typicode.com/) (mock REST API used for samples)

This guide matches the structure and versions declared in the project `pom.xml` at the time the project was created.
