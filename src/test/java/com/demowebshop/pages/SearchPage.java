
package com.demowebshop.pages;

import com.demowebshop.factory.DriverFactory;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.StaleElementReferenceException;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;
import java.util.List;

public class SearchPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // Locators

    private final By searchBox =
            By.id("small-searchterms");

    private final By searchButton =
            By.cssSelector(".search-box-button");

    private final By productTitles =
            By.cssSelector(".product-title a");

    private final By noResultsMessage =
            By.xpath("//*[contains(text(),'No products were found')]");

    // Constructor

    public SearchPage() {

        driver = DriverFactory.getDriver();

        wait = new WebDriverWait(
                driver, Duration.ofSeconds(15)
        );

        wait.ignoring(
                StaleElementReferenceException.class
        );
    }

    public void openHomePage() {

        driver.get(
                "https://demowebshop.tricentis.com/"
        );
    }

    public void enterSearchKeyword(String keyword) {

        WebElement element = wait.until(
                ExpectedConditions
                        .visibilityOfElementLocated(searchBox)
        );

        element.clear();

        element.sendKeys(keyword);
    }

    public void clickSearch() {

        wait.until(
                ExpectedConditions
                        .elementToBeClickable(searchButton)
        ).click();

        wait.until(
                ExpectedConditions.urlContains("/search")
        );

        // Wait until search results or no-results
        // message becomes available

        wait.until(ExpectedConditions.or(
                ExpectedConditions
                        .visibilityOfElementLocated(productTitles),

                ExpectedConditions
                        .visibilityOfElementLocated(noResultsMessage)
        ));
    }

    public int getProductCount() {

        return driver.findElements(productTitles).size();
    }

    public boolean isRelevantProductDisplayed(
            String keyword) {

        return wait.until(currentDriver -> {

            List<WebElement> products =
                    currentDriver.findElements(productTitles);

            for (WebElement product : products) {

                if (product.getText().toLowerCase()
                        .contains(keyword.toLowerCase())) {

                    return true;
                }
            }

            return false;
        });
    }

    public String getNoResultsMessage() {

        return wait.until(
                ExpectedConditions
                        .visibilityOfElementLocated(noResultsMessage)
        ).getText();
    }
}
