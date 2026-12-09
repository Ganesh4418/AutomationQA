# AutomationQA

Selenium and Cucumber UI automation for the [Demo Web Shop](https://demowebshop.tricentis.com/). The suite is written in Java and uses page objects, Gherkin feature files, and Excel-based test data.

## Technology

- Java 17
- Maven
- Selenium WebDriver 4.54.0 with Chrome
- Cucumber 7.20.1 with TestNG 7.10.2
- Apache POI 5.5.1 for Excel data

## Coverage

Feature scenarios cover login, registration, product search, shopping cart, checkout, and an end-to-end shopping journey. Cucumber hooks manage the browser lifecycle, update test results in the workbook, and capture screenshots when a scenario fails.

## Project layout

```text
src/test/java/com/demowebshop/
  factory/         WebDriver setup
  hooks/           Scenario setup, teardown, reporting
  pages/           Page objects
  runners/         Cucumber TestNG runner
  stepdefinitions/ Step implementations
  utilities/       Excel, screenshot, and scenario helpers
src/test/resources/
  features/        Gherkin scenarios
  testdata/        TestData.xlsx
```

## Requirements

- JDK 17
- Maven installed and available as `mvn`
- Google Chrome
- Internet access for Maven dependencies and Selenium Manager's driver setup

## Open in IntelliJ IDEA

Open the project folder or its `pom.xml` as a Maven project, then set the Project SDK to Java 17 and allow Maven to load the dependencies.

## Run

From the project root:

```bash
mvn clean test
```

The current `TestRunner` selects only the `@FailureDemo` tag to exercise failure reporting. To run the regression scenarios instead, change the tag expression in `src/test/java/com/demowebshop/runners/TestRunner.java` to `@Regression`, then run the Maven command again.

## Test data and reports

Test inputs are read from `src/test/resources/testdata/TestData.xlsx`. The hooks write each scenario's result back to that workbook, so a test run changes the workbook's result cells.

Cucumber HTML and JSON reports are written under `target/`. Failure screenshots are saved to `target/screenshots/`. Build output and generated browser evidence are excluded from version control.
