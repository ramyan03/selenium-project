package com.fdmgroup.rbc.stepdefinitions;

import com.fdmgroup.rbc.util.DriverUtilities;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class Hooks {
    private WebDriver driver;

    @Before
    public void setup(){
        driver = DriverUtilities.getInstance().getDriver();
        driver.manage().window().maximize();
    }

    @After
    public void tearDown(Scenario scenario){
        if(scenario.isFailed()){
            TakesScreenshot ts = (TakesScreenshot) driver;

            byte[] screenshot = ts.getScreenshotAs(OutputType.BYTES);
            scenario.attach(screenshot, "image/png", "Failure: " + scenario.getName());

            System.out.println("Screenshot captured: " + scenario.getName());
        }

        if(driver!=null){
            driver.quit();
        }
        DriverUtilities.resetInstance();
    }
}
