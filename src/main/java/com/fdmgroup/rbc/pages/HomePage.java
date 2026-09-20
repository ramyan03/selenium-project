package com.fdmgroup.rbc.pages;

import com.fdmgroup.rbc.testdata.TestData;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

import java.util.List;

public class HomePage extends BasePage {
    
    // By ID since xPath is unsafe with just one character
    @FindBy(id="q")
    private WebElement branchSearchInput;

    @FindBy(xpath = "//button[contains(@id,'branch-atm')]")
    private WebElement branchSearchButton;

    @FindBy(xpath = "//input[contains(@id,'intelli')]")
    private WebElement helpSearchInput;

    @FindBy(xpath = "//div[contains(@class,'fat-footer')]//a")
    private List<WebElement> footerLinks;

    public HomePage(WebDriver driver){
        super(driver);
    }

    public void navigateTo(){
        driver.get(TestData.BASE_URL);
    }

    public void navigateToFrench(){
        driver.get(TestData.FRENCH_URL);
    }


    public void hoverOverNavItem(String navItem) {
        WebElement link = driver.findElement(
            By.xpath("//li[contains(@class,'mega-menu-lob')]//a[contains(text(),'" + navItem + "')]"));
        hoverOver(link);
        try { 
            Thread.sleep(1000); 
        } catch (InterruptedException e) { 
            Thread.currentThread().interrupt(); 
        }
    }

    public boolean isNavDropdownVisible(String navItem) {
        try {
            String panelId = "mm-" + navItem.toLowerCase().replace(" ", "-");

            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(5));

            // Wait until aria-hidden is either "false" or not present
            // When dropdown opens, aria-hidden becomes "false"
            // We check the panel is NOT hidden (aria-hidden != "true")
            shortWait.until(driver -> {
                WebElement panel = driver.findElement(By.id(panelId));
                String ariaHidden = panel.getAttribute("aria-hidden");
                System.out.println("Panel: " + panelId + " aria-hidden: " + ariaHidden);
                return ariaHidden == null || "false".equals(ariaHidden);
            });

            return true;
        }
        catch (Exception e) {
            System.out.println("Dropdown not visible for: " + navItem);
            return false;
        }
    }

    public void scrollToBranchLocator(){
        scrollToElement(branchSearchInput);
    }

    public void searchBranch(String searchTerm){
        waitForClickable(branchSearchInput).clear();
        branchSearchInput.sendKeys(searchTerm);
        branchSearchButton.click();
    }

    public boolean isBranchSearchDisplayed(){
        return branchSearchInput.isDisplayed();
    }

    public void scrollToFooter(){
        scrollToBottom();
    }

    public int getFooterLinkCount(){
        return footerLinks.size();
    }

    public boolean isFooterLinkPresent(String linkText) {
        List<WebElement> matches = driver.findElements(
            By.xpath("//footer//a[contains(text(),'" + linkText + "')]"));
        return !matches.isEmpty();
    }
    public void printAllFooterLinks(){
        for(int i=0; i<footerLinks.size(); i++){
            System.out.println("Footer link " + i + ": " + footerLinks.get(i).getText());
        }
    }

    public void clickAccordionSection(String sectionName){
        WebElement accordion = driver.findElement(By.xpath("//a[contains(@class,'collapse-toggle') and contains(text(),'" + sectionName + "')]"));
        scrollToElement(accordion);
        jsClick(accordion);
        try {
            Thread.sleep(2000); // temporary
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public boolean isAccordionExpanded(String sectionName){
        WebElement accordion = driver.findElement(By.xpath("//a[contains(@class,'collapse-toggle') and contains(text(),'" + sectionName + "')]"));
        return "true".equals(accordion.getAttribute("aria-expanded"));
    }

    public void switchLanguage(){
        clickLanguageToggle();
    }
}
