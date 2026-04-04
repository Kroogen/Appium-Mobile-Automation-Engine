package com.mario.automation.pages;

import com.mario.automation.utils.Logs;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.qameta.allure.Step;
import org.openqa.selenium.WebElement;

public class SwipePage extends BasePage {

    @AndroidFindBy(accessibility = "Swipe-screen")
    private WebElement swipeScreen;

    @Override
    @Step("Swipe the Web page loading")
    public void waitPageLoad() {
        waitPage(swipeScreen, this.getClass().getSimpleName());
    }

    @Override
    @Step("Validating the Swipe page is loading successfully")
    public void verifyPage() {
        Logs.info(this.getClass(), "Validating the Web page is loading successfully");
        softAssert.assertTrue(swipeScreen.isDisplayed(), "The Swipe page is not displayed");
        softAssert.assertAll();
    }
}
