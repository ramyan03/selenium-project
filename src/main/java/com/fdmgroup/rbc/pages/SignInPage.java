package com.fdmgroup.rbc.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

// This is an Angular SPA — all elements render dynamically after page load

public class SignInPage extends BasePage
{

    @FindBy(xpath = "//input[contains(@aria-label,'Client Card')]")
    private WebElement usernameField;

    @FindBy(xpath = "//input[contains(@class,'password-input')]")
    private WebElement passwordField;

    @FindBy(xpath = "//*[contains(@class,'signinNextBtn')]")
    private WebElement signinNextButton;

    @FindBy(xpath = "//*[contains(@class,'rbc-error-wrapper__label') or contains(@class,'alertHeading')]")
    private WebElement errorMessage;

    public SignInPage(WebDriver driver){
        super(driver);
    }

    public boolean isOnSignInPage(){
        return driver.getCurrentUrl().contains("secure.royalbank.com")
            || driver.getCurrentUrl().contains("signin");
    }

    public boolean hasCorrectPageTitle(){
        return driver.getTitle().contains("Secure Sign In")
            || driver.getTitle().contains("RBC Royal Bank");
    }

    public void enterUsername(String username){
        WebElement user = wait.until(ExpectedConditions.visibilityOf(usernameField));
        user.clear();
        user.sendKeys(username);
        System.out.println("Entered username: " + username);
    }

    public void clickNextOrSignIn(){
    WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[contains(@class,'signinNextBtn')]")));
        btn.click();
        System.out.println("Clicked: " + btn.getText().trim());
    }


    public void enterPassword(String password){

        WebElement pass = wait.until(ExpectedConditions.visibilityOf(passwordField));
        pass.clear();
        pass.sendKeys(password);
        System.out.println("Entered password");
    }

    public void attemptSignIn(String username, String password){
        try{
            enterUsername(username);
            clickNextOrSignIn();
            enterPassword(password);
            clickNextOrSignIn();
        }
        catch (Exception e){
            System.out.println("Sign in flow error: " + e.getMessage());
        }
    }


    public boolean isErrorMessageDisplayed(){
        try{
            WebElement error = wait.until(ExpectedConditions.visibilityOf(errorMessage));
            System.out.println("Error message: " + error.getText());
            return error.isDisplayed();
        }
        catch (Exception e){
            System.out.println("No error message found: " + e.getMessage());
            return false;
        }
    }
}