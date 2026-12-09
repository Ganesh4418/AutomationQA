
package com.demowebshop.pages;

import com.demowebshop.factory.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegistrationPage {

    private final WebDriver driver;

    // Locators

    private final By male = By.id("gender-male");

    private final By female = By.id("gender-female");

    private final By firstName = By.id("FirstName");

    private final By lastName = By.id("LastName");

    private final By email = By.id("Email");

    private final By password = By.id("Password");

    private final By confirmPassword =
            By.id("ConfirmPassword");

    private final By registerButton =
            By.id("register-button");

    private final By successMessage =
            By.className("result");

    private final By passwordError =
            By.cssSelector(
                    "[data-valmsg-for='ConfirmPassword']"
            );

    // Constructor

    public RegistrationPage() {
        driver = DriverFactory.getDriver();
    }

    public void openRegistrationPage() {

        driver.get(
                "https://demowebshop.tricentis.com/register"
        );
    }

    public void selectGender(String gender) {

        if ("Male".equalsIgnoreCase(gender)) {

            driver.findElement(male).click();

        } else if ("Female".equalsIgnoreCase(gender)) {

            driver.findElement(female).click();

        } else {

            throw new IllegalArgumentException(
                    "Invalid gender: " + gender
            );
        }
    }

    public void enterFirstName(String value) {

        driver.findElement(firstName).sendKeys(value);
    }

    public void enterLastName(String value) {

        driver.findElement(lastName).sendKeys(value);
    }

    public void enterEmail(String value) {

        driver.findElement(email).sendKeys(value);
    }

    public void enterPassword(String value) {

        driver.findElement(password).sendKeys(value);
    }

    public void enterConfirmPassword(String value) {

        driver.findElement(confirmPassword).sendKeys(value);
    }

    public void clickRegister() {

        driver.findElement(registerButton).click();
    }

    public String getSuccessMessage() {

        return driver.findElement(successMessage).getText();
    }

    public String getPasswordError() {

        return driver.findElement(passwordError).getText();
    }
}
