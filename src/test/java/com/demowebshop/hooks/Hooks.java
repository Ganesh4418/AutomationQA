
package com.demowebshop.hooks;

import com.demowebshop.factory.DriverFactory;

import com.demowebshop.utilities.ExcelUtils;
import com.demowebshop.utilities.ScreenshotUtils;
import com.demowebshop.utilities.ScenarioContext;

import io.cucumber.java.Before;
import io.cucumber.java.After;
import io.cucumber.java.Scenario;
import io.cucumber.java.Status;

import org.openqa.selenium.WebDriver;

public class Hooks {

    @Before
    public void setUp() {

        ScenarioContext.clear();

        DriverFactory.initDriver();
    }

    @After
    public void tearDown(Scenario scenario) {

        try {

            WebDriver driver =
                    DriverFactory.getDriver();

            // Capture failure screenshot

            if (scenario.isFailed()
                    && driver != null) {

                try {

                    byte[] screenshot =
                            ScreenshotUtils.captureScreenshot(
                                    driver
                            );

                    scenario.attach(
                            screenshot,
                            "image/png",
                            "Failure Screenshot"
                    );

                    ScreenshotUtils.saveScreenshot(
                            screenshot,
                            scenario.getName()
                    );

                } catch (Exception e) {

                    System.err.println(
                            "Screenshot error: "
                                    + e.getMessage()
                    );
                }
            }

        } finally {

            try {

                updateExcelResult(scenario);

            } finally {

                try {

                    DriverFactory.quitDriver();

                } finally {

                    ScenarioContext.clear();
                }
            }
        }
    }

    private void updateExcelResult(Scenario scenario) {

        String sheetName =
                ScenarioContext.getSheetName();

        String testCaseId =
                ScenarioContext.getTestCaseId();

        String actualResult =
                ScenarioContext.getActualResult();

        String testStatus;

        if (scenario.getStatus() == Status.PASSED) {

            testStatus = "Pass";

        } else if (scenario.getStatus() == Status.FAILED) {

            testStatus = "Fail";

        } else {

            testStatus = scenario.getStatus().name();
        }

        if (actualResult == null || actualResult.isBlank()) {

            actualResult =
                    "No application result captured. Status: "
                            + scenario.getStatus();

        }

        if (scenario.isFailed()) {

            actualResult +=
                    " | Scenario failed. Check Cucumber report.";
        }

        if (sheetName != null
                && testCaseId != null) {

            ExcelUtils.updateTestResult(
                    sheetName,
                    testCaseId,
                    actualResult,
                    testStatus
            );

            scenario.log(
                    "Excel result updated: "
                            + testCaseId
                            + " - " + testStatus
            );

        } else {

            scenario.log(
                    "Excel update skipped: "
                            + "Test case ID not available"
            );
        }
    }
}
