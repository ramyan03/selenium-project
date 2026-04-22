package com.fdmgroup.rbc.pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BasePage {

    protected WebDriver driver;
    protected WebDriverWait wait;
    protected Actions actions;
    protected JavascriptExecutor js;

    @FindBy(xpath = "//a[contains(@id,'sign-in-btn')]")
    protected WebElement signInBtn;

    @FindBy(xpath = "//*[contains(@id,'nav-language')]")
    protected WebElement languageToggle;

    public BasePage(WebDriver driver){
        this.driver = driver;
        this.wait   = new WebDriverWait(driver, Duration.ofSeconds(15));
        this.actions = new Actions(driver);
        this.js     = (JavascriptExecutor) driver;
        PageFactory.initElements(driver, this);
    }

    public String getPageTitle(){
        return driver.getTitle();
    }

    public String getCurrentUrl(){
        return driver.getCurrentUrl();
    }

    public void refreshPage(){
        driver.navigate().refresh();
    }

    public WebElement waitForVisible(WebElement element){
        return wait.until(ExpectedConditions.visibilityOf(element));
    }

    public WebElement waitForClickable(WebElement element){
        return wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    public void scrollToElement(WebElement element){
        js.executeScript("arguments[0].scrollIntoView(true);", element);
    }

    public void jsClick(WebElement element){
        js.executeScript("arguments[0].click();", element);
    }

    public void scrollToBottom(){
        js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
    }

    public void hoverOver(WebElement element){
        actions.moveToElement(element).perform();
    }

    public void doubleClick(WebElement element){
        actions.doubleClick(element).perform();
    }

    public void clickSignIn(){
        waitForClickable(signInBtn).click();
    }

    public boolean isSignInButtonDisplayed(){
        return waitForVisible(signInBtn).isDisplayed();
    }

    public void clickLanguageToggle(){
        waitForClickable(languageToggle).click();
    }

    public String getLanguageToggleText(){
        return waitForVisible(languageToggle).getText();
    }

    
}
