package com.mario.automation.pages;

import com.mario.automation.utils.Logs;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.qameta.allure.Step;
import org.openqa.selenium.WebElement;

public class WebPage extends BasePage {

    @AndroidFindBy(accessibility = "WebdriverIO")
    private WebElement webImage;

    @Override
    @Step("Waiting the Web Page loading")
    public void waitPageLoad() {
        waitPage(webImage, this.getClass().getSimpleName());
    }

    @Override
    @Step("Validating the Web Page is loading successfully")
    public void verifyPage() {
        Logs.info(this.getClass(), "Verifying the Web Page is loading successfully");
        softAssert.assertTrue(webImage.isDisplayed(), "The Web Page is not displayed");
        softAssert.assertAll();
    }
}
