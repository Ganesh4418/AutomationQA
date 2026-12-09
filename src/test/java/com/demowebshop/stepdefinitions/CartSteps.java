
package com.demowebshop.stepdefinitions;

import com.demowebshop.pages.CartPage;
import com.demowebshop.pages.SearchPage;

import com.demowebshop.utilities.ExcelUtils;
import com.demowebshop.utilities.ScenarioContext;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import org.testng.Assert;

public class CartSteps {

    private SearchPage searchPage;

    private CartPage cartPage;

    private String productName;

    private String action;

    private String expectedResult;

    @Given("the user opens the store for cart testing")
    public void openStore() {

        searchPage = new SearchPage();

        cartPage = new CartPage();

        searchPage.openHomePage();
    }

    @When("the user selects a product for {string} from Excel")
    public void selectProductFromExcel(
            String testCaseId) {

        ScenarioContext.setTestCase(
                "Cart", testCaseId
        );

        String[] data = ExcelUtils.getTestData(
                "Cart", testCaseId
        );

        productName = data[0];

        action = data[1];

        expectedResult = data[2];

        searchPage.enterSearchKeyword(productName);

        searchPage.clickSearch();

        cartPage.selectProduct(productName);
    }

    @When("performs the cart action from Excel")
    public void performCartAction() {

        if (!"add".equalsIgnoreCase(action)
                && !"remove".equalsIgnoreCase(action)) {

            Assert.fail(
                    "Invalid cart action: " + action
            );
        }

        cartPage.addProductToCart();

        cartPage.openShoppingCart();

        boolean productAdded =
                cartPage.isProductInCart(productName);

        ScenarioContext.setActualResult(
                productAdded
                        ? productName + " added to cart"
                        : productName + " not found in cart"
        );

        Assert.assertTrue(
                productAdded,
                "Product was not added to cart"
        );

        if ("remove".equalsIgnoreCase(action)) {

            ScenarioContext.setActualResult(
                    "Product added; removal not yet verified"
            );

            cartPage.removeProductFromCart();
        }
    }

    @Then("the cart result should match the expected result from Excel")
    public void verifyCartResult() {

        if ("added".equalsIgnoreCase(expectedResult)) {

            boolean productPresent =
                    cartPage.isProductInCart(productName);

            ScenarioContext.setActualResult(
                    productPresent
                            ? productName
                            + " successfully added to cart"
                            : productName
                            + " not found in cart"
            );

            Assert.assertTrue(
                    productPresent,
                    "Expected product was not found in cart"
            );

        } else if ("empty".equalsIgnoreCase(expectedResult)) {

            boolean cartEmpty =
                    cartPage.isCartEmpty();

            ScenarioContext.setActualResult(
                    cartEmpty
                            ? "Product removed. Shopping cart is empty"
                            : "Shopping cart is not empty"
            );

            Assert.assertTrue(
                    cartEmpty,
                    "Shopping cart is not empty"
            );

        } else {

            Assert.fail(
                    "Invalid expected result: "
                            + expectedResult
            );
        }
    }
}
