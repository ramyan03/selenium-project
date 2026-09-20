Feature: Language Toggle

  Background:
    Given the user is on the RBC home page

  Scenario: Page loads in English by default
    Then the page title should contain "RBC Royal Bank"

  Scenario: Language toggle button is visible on the home page
    Then the language toggle should be displayed

  Scenario: Refreshing the page keeps the same URL
    When the user refreshes the page
    Then the URL should contain "rbcroyalbank.com"

  Scenario Outline: Navigating directly to language versions shows correct title
    When the user navigates to "<url>"
    Then the page title should contain "<expectedTitle>"

    Examples:
      | url                                              | expectedTitle  |
      | https://www.rbcroyalbank.com/personal.html       | RBC Royal Bank |
      | https://www.rbcroyalbank.com/fr/personal.html    | RBC            |
