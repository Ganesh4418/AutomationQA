
package com.demowebshop.stepdefinitions;

import com.demowebshop.pages.RegistrationPage;
import com.demowebshop.utilities.ExcelUtils;
import com.demowebshop.utilities.ScenarioContext;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import org.testng.Assert;

import java.util.UUID;

public class RegistrationSteps {

    private RegistrationPage registrationPage;

    private String expectedResult;

    @Given("the user is on the registration page")
    public void navigateToRegistrationPage() {

        registrationPage = new RegistrationPage();

        registrationPage.openRegistrationPage();
    }

    @When("the user enters registration details for {string} from Excel")
    public void enterRegistrationDetails(String testCaseId) {

        ScenarioContext.setTestCase(
                "Registration", testCaseId
        );

        String[] data = ExcelUtils.getTestData(
                "Registration", testCaseId
        );

        String gender = data[0];
        String firstName = data[1];
        String lastName = data[2];
        String email = data[3];
        String password = data[4];
        String confirmPassword = data[5];

        expectedResult = data[6];

        if ("AUTO".equalsIgnoreCase(email)) {

            email = "test." + UUID.randomUUID()
                    + "@example.com";
        }

        registrationPage.selectGender(gender);

        registrationPage.enterFirstName(firstName);

        registrationPage.enterLastName(lastName);

        registrationPage.enterEmail(email);

        registrationPage.enterPassword(password);

        registrationPage.enterConfirmPassword(
                confirmPassword
        );
    }

    @When("clicks on the register button")
    public void clickRegisterButton() {

        registrationPage.clickRegister();
    }

    @Then("the registration result should match the expected result from Excel")
    public void verifyRegistrationResult() {

        if ("success".equalsIgnoreCase(expectedResult)) {

            String actualResult =
                    registrationPage.getSuccessMessage();

            ScenarioContext.setActualResult(
                    actualResult
            );

            Assert.assertEquals(
                    actualResult,
                    "Your registration completed",
                    "Registration was unsuccessful"
            );

        } else if ("failure".equalsIgnoreCase(expectedResult)) {

            String actualResult =
                    registrationPage.getPasswordError();

            ScenarioContext.setActualResult(
                    actualResult
            );

            Assert.assertEquals(
                    actualResult,
                    "The password and confirmation password do not match.",
                    "Expected validation error was not displayed"
            );

        } else {

            Assert.fail(
                    "Invalid expected result: "
                            + expectedResult
            );
        }
    }
}
