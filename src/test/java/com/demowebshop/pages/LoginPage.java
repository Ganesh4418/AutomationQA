

package com.demowebshop.pages;

import com.demowebshop.factory.DriverFactory;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    private final WebDriver driver;

    // Locators

    private final By email =
            By.id("Email");

    private final By password =
            By.id("Password");

    private final By loginButton =
            By.cssSelector(".login-button");

    private final By logoutLink =
            By.className("ico-logout");

    private final By loginLink =
            By.className("ico-login");

    private final By errorMessage =
            By.className("validation-summary-errors");

    // Constructor

    public LoginPage() {

        driver = DriverFactory.getDriver();
    }

    // Navigate to Login Page

    public void openLoginPage() {

        driver.get(
                "https://demowebshop.tricentis.com/login"
        );
    }

    // Enter Email

    public void enterEmail(String userEmail) {

        driver.findElement(email).clear();

        driver.findElement(email)
                .sendKeys(userEmail);
    }

    // Enter Password

    public void enterPassword(String userPassword) {

        driver.findElement(password).clear();

        driver.findElement(password)
                .sendKeys(userPassword);
    }

    // Click Login Button

    public void clickLogin() {

        driver.findElement(loginButton).click();
    }

    // Verify Successful Login

    public boolean isLoginSuccessful() {

        return !driver.findElements(logoutLink).isEmpty()
                && driver.findElement(logoutLink).isDisplayed();
    }

    // Retrieve Login Error Message

    public String getErrorMessage() {

        return driver.findElement(errorMessage)
                .getText();
    }

    // Click Logout Link

    public void clickLogout() {

        driver.findElement(logoutLink).click();
    }

    // Verify Successful Logout

    public boolean isLogoutSuccessful() {

        return !driver.findElements(loginLink).isEmpty()
                && driver.findElement(loginLink).isDisplayed()
                && driver.findElements(logoutLink).isEmpty();
    }
}
