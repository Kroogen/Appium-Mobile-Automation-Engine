package com.mario.automation.pages;

import com.mario.automation.utils.Logs;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.qameta.allure.Step;
import org.openqa.selenium.WebElement;

public class MainPage extends BasePage {

    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Demo app for the appium-boilerplate\")")
    WebElement textLabel;

    @Override
    @Step("Waiting the MainPage loading")
    public void waitPageLoad() {
        waitPage(textLabel, this.getClass().getSimpleName());
    }

    @Override
    @Step("Validating the MainPage is loading successfully")
    public void verifyPage() {
        Logs.info(this.getClass(), "Validating the MainPage is loading successfully");
        softAssert.assertTrue(textLabel.isDisplayed(),
                "The text in the MainPage is not displayed");
        softAssert.assertAll();
    }

}
