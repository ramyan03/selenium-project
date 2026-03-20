package com.fdmgroup.rbc.stepdefinitions;

import com.fdmgroup.rbc.pages.HomePage;
import com.fdmgroup.rbc.util.DriverUtilities;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;

public class LanguageSteps
{
    private WebDriver driver;
    private HomePage homePage;

    private void init(){
        driver   = DriverUtilities.getInstance().getDriver();
        homePage = new HomePage(driver);
    }

    @Then("the page title should contain {string}")
    public void thePageTitleShouldContain(String expectedText){
        init();
        Assert.assertTrue(
            "Page title should contain: " + expectedText,
            driver.getTitle().contains(expectedText));
    }

    @Then("the language toggle should be displayed")
    public void theLanguageToggleShouldBeDisplayed(){
        init();
        Assert.assertTrue("Language toggle should be visible",
            homePage.getLanguageToggleText().contains("EN") ||
            homePage.getLanguageToggleText().contains("FR"));
    }

    @When("the user refreshes the page")
    public void theUserRefreshesThePage(){
        init();
        homePage.refreshPage();
    }
}