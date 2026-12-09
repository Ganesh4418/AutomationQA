
package com.demowebshop.stepdefinitions;

import com.demowebshop.pages.*;

import com.demowebshop.utilities.ExcelUtils;
import com.demowebshop.utilities.ScenarioContext;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import org.testng.Assert;

import java.util.UUID;

public class EndToEndSteps {

    private RegistrationPage registrationPage;
    private LoginPage loginPage;
    private SearchPage searchPage;
    private CartPage cartPage;
    private CheckoutPage checkoutPage;

    private String gender;
    private String firstName;
    private String lastName;
    private String email;
    private String password;
    private String productName;
    private String country;
    private String city;
    private String address;
    private String zipCode;
    private String phone;
    private String expectedResult;

    @Given("the customer opens the store for end-to-end testing")
    public void openStore() {

        registrationPage = new RegistrationPage();
        loginPage = new LoginPage();
        searchPage = new SearchPage();
        cartPage = new CartPage();
        checkoutPage = new CheckoutPage();

        searchPage.openHomePage();
    }

    @When("the customer registers using {string} from Excel")
    public void registerCustomer(String testCaseId) {

        ScenarioContext.setTestCase(
                "EndToEnd", testCaseId
        );

        ScenarioContext.setActualResult(
                "Reading E2E test data"
        );

        String[] data = ExcelUtils.getTestData(
                "EndToEnd", testCaseId
        );

        gender = data[0];
        firstName = data[1];
        lastName = data[2];
        email = data[3];
        password = data[4];
        productName = data[5];
        country = data[6];
        city = data[7];
        address = data[8];
        zipCode = data[9];
        phone = data[10];
        expectedResult = data[11];

        if ("AUTO".equalsIgnoreCase(email)) {

            email = "test." + UUID.randomUUID()
                    + "@example.com";
        }

        ScenarioContext.setActualResult(
                "Registration attempted; result not verified"
        );

        registrationPage.openRegistrationPage();

        registrationPage.selectGender(gender);
        registrationPage.enterFirstName(firstName);
        registrationPage.enterLastName(lastName);
        registrationPage.enterEmail(email);
        registrationPage.enterPassword(password);
        registrationPage.enterConfirmPassword(password);

        registrationPage.clickRegister();

        String registrationResult =
                registrationPage.getSuccessMessage();

        ScenarioContext.setActualResult(
                registrationResult
        );

        Assert.assertEquals(
                registrationResult,
                "Your registration completed",
                "Registration failed"
        );

        ScenarioContext.setActualResult(
                "Registration successful"
        );
    }

    @When("the customer logs out")
    public void logoutCustomer() {

        ScenarioContext.setActualResult(
                "Registration successful; logout attempted"
        );

        loginPage.clickLogout();

        boolean logoutSuccessful =
                loginPage.isLogoutSuccessful();

        ScenarioContext.setActualResult(
                logoutSuccessful
                        ? "Logout successful"
                        : "Logout unsuccessful"
        );

        Assert.assertTrue(
                logoutSuccessful,
                "Logout was unsuccessful"
        );
    }

    @When("the customer logs in using registered credentials")
    public void loginCustomer() {

        ScenarioContext.setActualResult(
                "Logout successful; login attempted"
        );

        loginPage.openLoginPage();

        loginPage.enterEmail(email);
        loginPage.enterPassword(password);

        loginPage.clickLogin();

        boolean loginSuccessful =
                loginPage.isLoginSuccessful();

        ScenarioContext.setActualResult(
                loginSuccessful
                        ? "Login successful"
                        : "Login unsuccessful"
        );

        Assert.assertTrue(
                loginSuccessful,
                "Login with registered credentials failed"
        );
    }

    @When("the customer searches and selects the product")
    public void searchProduct() {

        ScenarioContext.setActualResult(
                "Login successful; product search attempted"
        );

        searchPage.enterSearchKeyword(productName);

        searchPage.clickSearch();

        boolean productFound =
                searchPage.isRelevantProductDisplayed(
                        productName
                );

        ScenarioContext.setActualResult(
                productFound
                        ? "Relevant product found"
                        : "Expected product not found"
        );

        Assert.assertTrue(
                productFound,
                "Expected product was not found"
        );

        cartPage.selectProduct(productName);

        ScenarioContext.setActualResult(
                "Product selected successfully"
        );
    }

    @When("the customer adds the product to the shopping cart")
    public void addProductToCart() {

        ScenarioContext.setActualResult(
                "Product selected; add to cart attempted"
        );

        cartPage.addProductToCart();

        cartPage.openShoppingCart();

        boolean productAdded =
                cartPage.isProductInCart(productName);

        ScenarioContext.setActualResult(
                productAdded
                        ? "Product successfully added to cart"
                        : "Expected product not found in cart"
        );

        Assert.assertTrue(
                productAdded,
                "Expected product was not added to cart"
        );
    }

    @When("the customer proceeds to checkout")
    public void proceedToCheckout() {

        ScenarioContext.setActualResult(
                "Product added; checkout attempted"
        );

        checkoutPage.proceedToCheckout();
    }

    @When("the customer enters billing details from Excel")
    public void enterBillingDetails() {

        ScenarioContext.setActualResult(
                "Billing details submission attempted"
        );

        checkoutPage.enterBillingDetails(
                firstName,
                lastName,
                email,
                country,
                city,
                address,
                zipCode,
                phone
        );
    }

    @Then("the checkout result should match the expected result from Excel")
    public void verifyCheckoutResult() {

        if ("success".equalsIgnoreCase(expectedResult)) {

            ScenarioContext.setActualResult(
                    "Shipping address stage attempted"
            );

            checkoutPage.continueShippingAddress();

            ScenarioContext.setActualResult(
                    "Shipping method stage attempted"
            );

            checkoutPage.selectShippingMethod();

            ScenarioContext.setActualResult(
                    "Payment method stage attempted"
            );

            checkoutPage.selectPaymentMethod();

            ScenarioContext.setActualResult(
                    "Payment information stage attempted"
            );

            checkoutPage.continuePaymentInformation();

            ScenarioContext.setActualResult(
                    "Order confirmation attempted"
            );

            checkoutPage.confirmOrder();

            String actualResult =
                    checkoutPage.getOrderSuccessMessage();

            ScenarioContext.setActualResult(
                    actualResult
            );

            Assert.assertTrue(
                    actualResult.contains(
                            "Your order has been successfully processed"
                    ),
                    "Order placement failed"
            );

        } else if ("failure".equalsIgnoreCase(expectedResult)) {

            ScenarioContext.setActualResult(
                    "Checking billing address validation"
            );

            String validationMessage =
                    checkoutPage.getAddressValidationMessage();

            ScenarioContext.setActualResult(
                    validationMessage
            );

            Assert.assertTrue(
                    validationMessage.toLowerCase()
                            .contains("required"),
                    "Expected address validation error was not displayed"
            );

        } else {

            Assert.fail(
                    "Invalid expected result: "
                            + expectedResult
            );
        }
    }
}
