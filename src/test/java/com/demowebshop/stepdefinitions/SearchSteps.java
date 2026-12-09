
package com.demowebshop.stepdefinitions;

import com.demowebshop.pages.SearchPage;
import com.demowebshop.utilities.ExcelUtils;
import com.demowebshop.utilities.ScenarioContext;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import org.openqa.selenium.TimeoutException;

import org.testng.Assert;

public class SearchSteps {

    private SearchPage searchPage;

    private String searchKeyword;

    private String expectedResult;

    @Given("the user is on the home page")
    public void navigateToHomePage() {

        searchPage = new SearchPage();

        searchPage.openHomePage();
    }

    @When("the user enters search keyword for {string} from Excel")
    public void enterSearchKeywordFromExcel(
            String testCaseId) {

        ScenarioContext.setTestCase(
                "Search", testCaseId
        );

        String[] data = ExcelUtils.getTestData(
                "Search", testCaseId
        );

        searchKeyword = data[0];

        expectedResult = data[1];

        searchPage.enterSearchKeyword(searchKeyword);
    }

    @When("clicks on the search button")
    public void clickSearchButton() {

        searchPage.clickSearch();
    }

    @Then("the search result should match the expected result from Excel")
    public void verifySearchResult() {

        int productCount =
                searchPage.getProductCount();

        if ("success".equalsIgnoreCase(expectedResult)) {

            ScenarioContext.setActualResult(
                    productCount + " product(s) displayed"
            );

            Assert.assertTrue(
                    productCount > 0,
                    "No products were displayed"
            );

            boolean relevantProduct;

            try {

                relevantProduct =
                        searchPage.isRelevantProductDisplayed(
                                searchKeyword
                        );

            } catch (TimeoutException e) {

                relevantProduct = false;
            }

            ScenarioContext.setActualResult(
                    productCount
                            + " product(s) displayed. "
                            + "Relevant product found: "
                            + relevantProduct
            );

            Assert.assertTrue(
                    relevantProduct,
                    "No relevant product was displayed"
            );

        } else if ("failure".equalsIgnoreCase(expectedResult)) {

            ScenarioContext.setActualResult(
                    productCount + " product(s) displayed"
            );

            Assert.assertEquals(
                    productCount,
                    0,
                    "Unexpected products were displayed"
            );

            String actualResult =
                    searchPage.getNoResultsMessage();

            ScenarioContext.setActualResult(
                    actualResult
            );

            Assert.assertTrue(
                    actualResult.contains(
                            "No products were found"
                    ),
                    "Expected no results message was not displayed"
            );

        } else {

            Assert.fail(
                    "Invalid expected result: "
                            + expectedResult
            );
        }
    }
}
