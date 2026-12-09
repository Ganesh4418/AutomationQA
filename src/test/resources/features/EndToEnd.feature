@E2E @Regression
Feature: End-to-end customer shopping journey

  Background:
    Given the customer opens the store for end-to-end testing

  Scenario Outline: Verify complete customer shopping journey
    When the customer registers using "<testCaseId>" from Excel
    And the customer logs out
    And the customer logs in using registered credentials
    And the customer searches and selects the product
    And the customer adds the product to the shopping cart
    And the customer proceeds to checkout
    And the customer enters billing details from Excel
    Then the checkout result should match the expected result from Excel

    @Positive
    Examples: Successful order placement
      | testCaseId |
      | TC_E2E_001 |

    @Negative
    Examples: Invalid billing address
      | testCaseId |
      | TC_E2E_002 |
