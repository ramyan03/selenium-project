package com.fdmgroup.rbc.stepdefinitions;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
    // Path to .feature files
    features = "src/test/resources/features",

    // Package containing all step definition classes and Hooks
    glue = "com.fdmgroup.rbc.stepdefinitions",

    plugin = {
        "pretty",
        "html:reports/cucumber-report.html",
        "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm",
        "json:target/cucumber.json"
    },
    monochrome = true
)
public class TestRunner{
    
}