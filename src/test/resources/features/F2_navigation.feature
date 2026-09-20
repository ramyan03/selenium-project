Feature: Navigation and Page Interactions

  Background:
    Given the user is on the RBC home page

  Scenario: Branch locator heading is visible after scrolling
    When the user scrolls to the bottom of the page
    Then the branch locator heading should be displayed

  Scenario: Branch search input accepts text
    When the user scrolls to the bottom of the page
    And the user types "Toronto" into the branch search
    Then the branch search should redirect to the maps page

  Scenario: Footer contains key links
    When the user scrolls to the bottom of the page
    Then the footer should contain a "Legal" link
    And the footer should contain a "Privacy & Security" link
    And the footer should contain an "Accessibility" link

  Scenario: User can expand an accordion section
    When the user clicks the "Buying a Home" accordion
    Then the "Buying a Home" accordion should be expanded

  Scenario Outline: Hovering over nav items reveals dropdown menus
    When the user hovers over the "<navItem>" nav link
    Then a dropdown menu should appear for "<navItem>"

    Examples:
      | navItem      |
      | Accounts     |
      | Credit Cards |
      | Mortgages    |
      | Investments  |

  Scenario Outline: Multiple accordion sections can be expanded
    When the user clicks the "<section>" accordion
    Then the "<section>" accordion should be expanded

    Examples:
      | section             |
      | Buying a Home       |
      | Retirement Planning |
      | New to Canada       |
