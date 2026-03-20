# RBC Royal Bank – Selenium Automation Framework

### Author: Ramyan Chelvanathan
### Date: March 20, 2026

## Overview
Automated test framework for [rbcroyalbank.com](https://www.rbcroyalbank.com/personal.html) built with Selenium WebDriver, Cucumber BDD, Java, and JUnit 4. Tests cover sign in, language toggle, navigation, and page interactions.

---

## How to Run

### Prerequisites
- Java 17+
- Maven 3.8+
- Chrome browser installed

### Run all tests
```
mvn test
```

### View Allure report
```
mvn allure:serve
```
Opens the report automatically in your browser after tests complete.

### HTML report location
```
reports/cucumber-report.html
```

---

## Features and Scenarios

### signin.feature
- Sign In button is visible on the home page
- Clicking Sign In redirects to secure.royalbank.com
- Leaving username blank shows an error message
- Invalid credentials show an error message
- *(Scenario Outline)* Sign In button accessible from Mortgages, Credit Cards, Investments pages

### language.feature
- Page loads in English by default
- Language toggle is visible on the home page
- Refreshing the page keeps the same URL
- *(Scenario Outline)* English and French URLs show correct page titles

### navigation.feature
- Branch locator is visible after scrolling
- Branch search redirects to maps page
- Footer contains Legal, Privacy and Accessibility links
- User can expand an accordion section
- *(Scenario Outline)* Hovering over nav items reveals dropdowns — Accounts, Credit Cards, Mortgages, Investments
- *(Scenario Outline)* Multiple accordion sections can be expanded — Buying a Home, Retirement Planning, New to Canada

---

## Selenium Techniques Demonstrated
- Page Object Model with Page Factory and @FindBy
- Dynamic XPath with contains() — parameterized at runtime from Scenario Outline Examples table
- Actions class — hover over nav items to trigger mega menu dropdowns
- JavascriptExecutor — scroll to element, scroll to bottom, JS click
- Explicit waits — WebDriverWait with ExpectedConditions and lambda conditions
- Screenshot on failure — automatically attached to Allure report via Hooks.java
- Page refresh — driver.navigate().refresh()
- OOP — inheritance via BasePage, encapsulation via private fields and public methods
- Scenario Outline — data driven testing across all three feature files