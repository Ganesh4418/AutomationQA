
@Registration @Regression
Feature: Registration functionality

  Background:
    Given the user is on the registration page

  Scenario Outline: Verify registration using Excel test data
    When the user enters registration details for "<testCaseId>" from Excel
    And clicks on the register button
    Then the registration result should match the expected result from Excel

    @Smoke @Positive
    Examples: Valid registration
      | testCaseId |

      | TC_REG_001 |

    @Negative
    Examples: Invalid registration
      | testCaseId |
      | TC_REG_002 |
