
package com.demowebshop.pages;

import com.demowebshop.factory.DriverFactory;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;
import java.util.List;

public class CartPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // Locators

    private final By addToCartButton =
            By.cssSelector(".add-to-cart-button");

    private final By cartNotification =
            By.cssSelector("#bar-notification.success");

    private final By shoppingCartLink =
            By.cssSelector(".ico-cart");

    private final By cartProducts =
            By.cssSelector(".cart .product-name");

    private final By removeCheckbox =
            By.name("removefromcart");

    private final By updateCartButton =
            By.name("updatecart");

    private final By emptyCartMessage =
            By.xpath("//*[contains(text(),'Your Shopping Cart is empty')]");

    // Constructor

    public CartPage() {

        driver = DriverFactory.getDriver();

        wait = new WebDriverWait(
                driver, Duration.ofSeconds(10)
        );
    }

    public void selectProduct(String productName) {

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.linkText(productName)
                )
        ).click();
    }

    public void addProductToCart() {

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        addToCartButton
                )
        ).click();

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        cartNotification
                )
        );
    }

    public void openShoppingCart() {

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        shoppingCartLink
                )
        ).click();
    }

    public boolean isProductInCart(String productName) {

        List<WebElement> products =
                driver.findElements(cartProducts);

        for (WebElement product : products) {

            if (product.getText()
                    .equalsIgnoreCase(productName)) {

                return true;
            }
        }

        return false;
    }

    public void removeProductFromCart() {

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        removeCheckbox
                )
        ).click();

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        updateCartButton
                )
        ).click();
    }

    public boolean isCartEmpty() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        emptyCartMessage
                )
        ).isDisplayed()
                && driver.findElements(cartProducts).isEmpty();
    }
}
