
package com.demowebshop.stepdefinitions;

import com.demowebshop.pages.LoginPage;
import com.demowebshop.utilities.ExcelUtils;

import com.demowebshop.utilities.ScenarioContext;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import org.testng.Assert;

public class LoginSteps {

    private LoginPage loginPage;

    private String expectedResult;

    @Given("the user is on the login page")
    public void navigateToLoginPage() {

        loginPage = new LoginPage();

        loginPage.openLoginPage();
    }

    @When("the user enters credentials for {string} from Excel")
    public void enterCredentialsFromExcel(String testCaseId) {

        ScenarioContext.setTestCase("Login", testCaseId);

        String[] data = ExcelUtils.getTestData(
                "Login", testCaseId
        );

        String email = data[0];

        String password = data[1];

        expectedResult = data[2];

        loginPage.enterEmail(email);

        loginPage.enterPassword(password);
    }

    @When("clicks on the login button")
    public void clickLoginButton() {

        loginPage.clickLogin();
    }


    @Then("the login result should match the expected result from Excel")
    public void verifyLoginResult() {

        boolean loginSuccessful =
                loginPage.isLoginSuccessful();

        if (loginSuccessful) {

            ScenarioContext.setActualResult(
                    "Login successful"
            );

        } else {

            String errorMessage =
                    loginPage.getErrorMessage();

            ScenarioContext.setActualResult(
                    errorMessage
            );
        }

        if ("success".equalsIgnoreCase(expectedResult)) {

            Assert.assertTrue(
                    loginSuccessful,
                    "Expected successful login"
            );

        } else if ("failure".equalsIgnoreCase(expectedResult)) {

            Assert.assertFalse(
                    loginSuccessful,
                    "Unexpected successful login"
            );

            Assert.assertTrue(
                    ScenarioContext.getActualResult()
                            .contains("Login was unsuccessful"),
                    "Expected login error was not displayed"
            );

        } else {

            Assert.fail(
                    "Invalid expected result: "
                            + expectedResult
            );
        }
    }
}
