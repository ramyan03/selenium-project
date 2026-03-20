package com.fdmgroup.rbc.stepdefinitions;

import com.fdmgroup.rbc.pages.HomePage;
import com.fdmgroup.rbc.util.DriverUtilities;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;

public class NavigationSteps
{
    private WebDriver driver;
    private HomePage homePage;

    private void init(){
        driver   = DriverUtilities.getInstance().getDriver();
        homePage = new HomePage(driver);
    }

    @When("the user scrolls to the bottom of the page")
    public void theUserScrollsToTheBottomOfThePage(){
        init();
        homePage.scrollToFooter();
    }

    @Then("the branch locator heading should be displayed")
    public void theBranchLocatorHeadingShouldBeDisplayed(){
        init();
        homePage.scrollToBranchLocator();
        Assert.assertTrue(
            "Branch search input should be visible",
            homePage.isBranchSearchDisplayed());
    }

    @And("the user types {string} into the branch search")
    public void theUserTypesIntoBranchSearch(String searchTerm){
        init();
        homePage.scrollToBranchLocator();
        homePage.searchBranch(searchTerm);
    }

    @Then("the branch search should redirect to the maps page")
    public void theBranchSearchShouldRedirectToMapsPage(){
        init();
        Assert.assertTrue(
            "Should redirect to maps page",
            driver.getCurrentUrl().contains("maps.rbcroyalbank.com")
            || driver.getCurrentUrl().contains("maps"));
    }


    @Then("the footer should contain a {string} link")
    public void theFooterShouldContainLink(String linkText){
        init();
        homePage.scrollToFooter();
        homePage.printAllFooterLinks();
        Assert.assertTrue(
            "Footer should contain link: " + linkText,
            homePage.isFooterLinkPresent(linkText));
    }

    @And("the footer should contain an {string} link")
    public void theFooterShouldContainAnLink(String linkText){
        theFooterShouldContainLink(linkText);
    }

    @When("the user hovers over the {string} nav link")
    public void theUserHoversOverTheNavLink(String navItem){
        init();
        homePage.hoverOverNavItem(navItem);
    }

    @Then("a dropdown menu should appear for {string}")
    public void aDropdownMenuShouldAppearFor(String navItem){
        init();
        Assert.assertTrue(
            "Dropdown should be visible for: " + navItem,
            homePage.isNavDropdownVisible(navItem));
    }

    @When("the user clicks the {string} accordion")
    public void theUserClicksTheAccordion(String sectionName){
        init();
        homePage.clickAccordionSection(sectionName);
    }

    @Then("the {string} accordion should be expanded")
    public void theAccordionShouldBeExpanded(String sectionName){
        init();
        Assert.assertTrue(
            sectionName + " accordion should be expanded",
            homePage.isAccordionExpanded(sectionName));
    }
}