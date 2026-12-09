
@Search @Regression
Feature: Product search functionality

  Background:
    Given the user is on the home page

  Scenario Outline: Verify product search using Excel test data
    When the user enters search keyword for "<testCaseId>" from Excel
    And clicks on the search button
    Then the search result should match the expected result from Excel

    @Smoke @Positive
    Examples: Valid product search
      | testCaseId    |
      | TC_SEARCH_001 |

    @Negative
    Examples: Invalid product search
      | testCaseId    |
      | TC_SEARCH_002 |
