package com.fdmgroup.rbc.util;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class DriverUtilities {
    private static DriverUtilities instance;
    private WebDriver webDriver;

    private DriverUtilities(){
        super();
    }

    public static DriverUtilities getInstance(){
        if(instance == null){
            instance = new DriverUtilities();
        }
        return instance;
    }

    public static void resetInstance() {
        instance = null;
    }

    public WebDriver getDriver(){
        if(webDriver == null){
            createDriver();
        }

        return webDriver;
    }

    public void createDriver(){

        String browserName = getBrowserName();

        switch(browserName){
            case "Chrome":
                WebDriverManager.chromedriver().setup();
                this.webDriver = new ChromeDriver();
                break;
            case "Firefox":
                WebDriverManager.firefoxdriver().setup();
                this.webDriver = new FirefoxDriver();
                break;
            default:
                throw new IllegalArgumentException("Unsupported browser: " + browserName);
        }

    }

    private String getBrowserName(){
        Properties config = new Properties();
        try{
            config.load(new FileInputStream("src/test/resources/config.properties"));
        } catch (IOException e){
            e.printStackTrace();
        }

        return config.getProperty("browser");
    }


}
