package com.mario.automation.pages;

import com.mario.automation.core.DriverManager;
import com.mario.automation.utils.Logs;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.asserts.SoftAssert;

import java.time.Duration;

public abstract class BasePage {

    protected final AppiumDriver driver;
    protected final SoftAssert softAssert;
    private final WebDriverWait wait;

    public BasePage() {
        this.driver = DriverManager.getDriver();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.softAssert = new SoftAssert();
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    protected void click(WebElement element) {
        if (element != null) {
            wait.until(ExpectedConditions.elementToBeClickable(element)).click();
            Logs.info(this.getClass(), "The element is clicked");
        } else {
            Logs.error(this.getClass(), "The element to be clicked is Null");
            throw new RuntimeException("Cannot click a null element");
        }
    }

    protected WebElement find(By locator) {
        if (locator != null) {
            return driver.findElement(locator);
        } else {
            Logs.error(this.getClass(), "The locator to be found is Null");
            throw new RuntimeException("The locator to be found is Null");
        }
    }

    protected void waitPage(WebElement element, String pageName) {
        if (element != null) {
            Logs.info(this.getClass(), "Waiting the page: %s loads", pageName);
            wait.until(ExpectedConditions.visibilityOf(element));
            Logs.info(this.getClass(), "The page: %s load successfully", pageName);
        } else {
            Logs.error(this.getClass(), "The reference to page %s is Null", pageName);
            throw new RuntimeException("The reference to page " + pageName + " is Null");
        }
    }

    public abstract void waitPageLoad();

    public abstract void verifyPage();

}
