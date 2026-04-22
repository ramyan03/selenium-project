Feature: Sign In

  Background:
    Given the user is on the RBC home page

  Scenario: Sign In button is visible on the home page
    Then the Sign In button should be displayed

  Scenario: Clicking Sign In redirects to the secure sign in page
    When the user clicks the Sign In button
    Then the URL should contain "secure.royalbank.com"
    And the sign in page title should be correct

  Scenario: Failed sign in with invalid credentials shows an error
    When the user clicks the Sign In button
    And the user attempts to sign in with invalid credentials
    Then an error message should be displayed on the sign in page

  Scenario: Leaving username blank and clicking Next shows an error
    When the user clicks the Sign In button
    And the user clicks Next without entering a username
    Then an error message should be displayed on the sign in page

  Scenario Outline: Sign In button is accessible from multiple RBC pages
    When the user navigates to "<url>"
    Then the Sign In button should be displayed

    Examples:
      | url                                                  |
      | https://www.rbcroyalbank.com/mortgages/index.html    |
      | https://www.rbcroyalbank.com/credit-cards/index.html |
      | https://www.rbcroyalbank.com/investments/index.html  |
