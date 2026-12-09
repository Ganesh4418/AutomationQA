
package com.demowebshop.pages;

import com.demowebshop.factory.DriverFactory;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

public class CheckoutPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    public CheckoutPage() {

        driver = DriverFactory.getDriver();

        wait = new WebDriverWait(
                driver, Duration.ofSeconds(15)
        );
    }

    // Reusable click method

    private void click(By locator) {

        wait.until(
                ExpectedConditions
                        .elementToBeClickable(locator)
        ).click();
    }

    // Reusable input method

    private void enterText(By locator, String value) {

        WebElement element = wait.until(
                ExpectedConditions
                        .visibilityOfElementLocated(locator)
        );

        element.clear();

        if (value != null && !value.isEmpty()) {

            element.sendKeys(value);
        }
    }

    public void proceedToCheckout() {

        WebElement terms = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.id("termsofservice")
                )
        );

        if (!terms.isSelected()) {

            terms.click();
        }

        click(By.id("checkout"));
    }

    public void enterBillingDetails(
            String firstName,
            String lastName,
            String email,
            String country,
            String city,
            String address,
            String zipCode,
            String phone) {

        enterText(
                By.id("BillingNewAddress_FirstName"),
                firstName
        );

        enterText(
                By.id("BillingNewAddress_LastName"),
                lastName
        );

        enterText(
                By.id("BillingNewAddress_Email"),
                email
        );

        WebElement countryDropdown = wait.until(
                ExpectedConditions
                        .visibilityOfElementLocated(
                                By.id(
                                        "BillingNewAddress_CountryId"
                                )
                        )
        );

        new Select(countryDropdown)
                .selectByVisibleText(country);

        enterText(
                By.id("BillingNewAddress_City"),
                city
        );

        enterText(
                By.id("BillingNewAddress_Address1"),
                address
        );

        enterText(
                By.id("BillingNewAddress_ZipPostalCode"),
                zipCode
        );

        enterText(
                By.id("BillingNewAddress_PhoneNumber"),
                phone
        );

        click(By.cssSelector(
                "#billing-buttons-container input.button-1"
        ));
    }

    public void continueShippingAddress() {

        click(By.cssSelector(
                "#shipping-buttons-container input.button-1"
        ));
    }

    public void selectShippingMethod() {

        click(By.id("shippingoption_0"));

        click(By.cssSelector(
                "#shipping-method-buttons-container input.button-1"
        ));
    }


    public void selectPaymentMethod() {

        By cashOnDelivery = By.xpath(
                "//input[@type='radio' and " +
                        "contains(@value,'CashOnDelivery')]"
        );

        WebElement paymentOption = wait.until(
                ExpectedConditions.elementToBeClickable(
                        cashOnDelivery
                )
        );

        if (!paymentOption.isSelected()) {

            paymentOption.click();
        }

        wait.until(
                ExpectedConditions.elementToBeSelected(
                        cashOnDelivery
                )
        );

        System.out.println(
                "Cash on Delivery selected successfully"
        );

        click(By.cssSelector(
                "#payment-method-buttons-container .button-1"
        ));

        System.out.println(
                "Payment Method Continue clicked"
        );

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("payment-info-buttons-container")
                )
        );
    }



    public void continuePaymentInformation() {

        By paymentInfoContinue = By.cssSelector(
                "#payment-info-buttons-container .button-1"
        );

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        paymentInfoContinue
                )
        ).click();

        System.out.println(
                "Payment Information Continue clicked"
        );

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("confirm-order-buttons-container")
                )
        );
    }


    public void confirmOrder() {

        click(By.cssSelector(
                "#confirm-order-buttons-container input.button-1"
        ));
    }

    public String getOrderSuccessMessage() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath(
                                "//*[contains(text()," +
                                        "'Your order has been successfully processed')]"
                        )
                )
        ).getText();
    }

    public String getAddressValidationMessage() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(
                                "[data-valmsg-for='BillingNewAddress.Address1']"
                        )
                )
        ).getText();
    }
}
