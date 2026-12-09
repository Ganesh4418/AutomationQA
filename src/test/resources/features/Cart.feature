
@Cart @Regression
Feature: Shopping cart functionality

  Background:
    Given the user opens the store for cart testing

  Scenario Outline: Verify shopping cart using Excel test data
    When the user selects a product for "<testCaseId>" from Excel
    And performs the cart action from Excel
    Then the cart result should match the expected result from Excel

    @Smoke
    Examples: Add product
      | testCaseId  |
      | TC_CART_001 |

    Examples: Remove product
      | testCaseId  |
      | TC_CART_002 |
