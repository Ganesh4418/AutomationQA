
@Login @Regression
Feature: Login functionality

  Background:
    Given the user is on the login page

  Scenario Outline: Verify login using Excel test data
    When the user enters credentials for "<testCaseId>" from Excel
    And clicks on the login button
    Then the login result should match the expected result from Excel

    @Smoke @Positive
    Examples: Valid credentials
      | testCaseId   |
      | TC_LOGIN_001 |

    @Negative
    Examples: Invalid credentials
      | testCaseId   |
      | TC_LOGIN_002 |
      | TC_LOGIN_003 |
      | TC_LOGIN_004 |

    @FailureDemo
    Examples: Intentional failure for reporting verification
      | testCaseId   |
      | TC_LOGIN_005 |