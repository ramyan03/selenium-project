package com.fdmgroup.rbc.stepdefinitions;

import com.fdmgroup.rbc.pages.HomePage;
import com.fdmgroup.rbc.pages.SignInPage;
import com.fdmgroup.rbc.testdata.TestData;
import com.fdmgroup.rbc.util.DriverUtilities;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;

public class SignInSteps
{
    private WebDriver driver;
    private HomePage homePage;
    private SignInPage signInPage;

    private void init()
    {
        driver     = DriverUtilities.getInstance().getDriver();
        homePage   = new HomePage(driver);
        signInPage = new SignInPage(driver);
    }

    // Background

    @Given("the user is on the RBC home page")
    public void theUserIsOnTheRBCHomePage(){
        init();
        homePage.navigateTo();
    }

    @When("the user navigates to {string}")
    public void theUserNavigatesTo(String url){
        init();
        driver.get(url);
    }

    @Then("the Sign In button should be displayed")
    public void theSignInButtonShouldBeDisplayed(){
        init();
        Assert.assertTrue(
            "Sign In button should be visible on the page",
            homePage.isSignInButtonDisplayed());
    }

    @When("the user clicks the Sign In button")
    public void theUserClicksTheSignInButton(){
        init();
        homePage.clickSignIn();
    }

    @Then("the URL should contain {string}")
    public void theUrlShouldContain(String fragment){
        init();
        Assert.assertTrue(
            "URL should contain: " + fragment,
            driver.getCurrentUrl().contains(fragment));
    }

    @And("the sign in page title should be correct")
    public void theSignInPageTitleShouldBeCorrect(){
        init();
        Assert.assertTrue(
            "Sign in page title should contain RBC Royal Bank",
            signInPage.hasCorrectPageTitle());
    }

    @And("the user attempts to sign in with invalid credentials")
    public void theUserAttemptsToSignInWithInvalidCredentials(){
        init();
        signInPage.attemptSignIn(TestData.INVALID_USERNAME, TestData.INVALID_PASSWORD);
    }

    @And("the user clicks Next without entering a username")
    public void theUserClicksNextWithoutEnteringAUsername(){
        init();
        signInPage.clickNextOrSignIn();
    }

    @Then("an error message should be displayed on the sign in page")
    public void anErrorMessageShouldBeDisplayedOnTheSignInPage(){
        init();
        Assert.assertTrue(
            "An error message should appear after invalid sign in attempt",
            signInPage.isErrorMessageDisplayed());
    }
}