package com.mario.automation.runners;

import com.mario.automation.core.DriverFactory;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"com.mario.automation.steps", "com.mario.automation.hooks"},
        plugin = {"pretty", "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm", "json:target/cucumber-reports/Cucumber.json"},
        monochrome = true,
        tags = "@Smoke"
)

public class SmokeRunner extends AbstractTestNGCucumberTests {

    @BeforeSuite
    public void beforeSuite() {
        DriverFactory.startServer();
    }

    @AfterSuite
    public void afterSuite() {
        DriverFactory.stopServer();
    }

}
