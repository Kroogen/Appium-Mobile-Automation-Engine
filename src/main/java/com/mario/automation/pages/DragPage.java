package com.mario.automation.pages;

import com.mario.automation.utils.Logs;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.qameta.allure.Step;
import org.openqa.selenium.WebElement;

public class DragPage extends BasePage {

    @AndroidFindBy(accessibility = "Drag-drop-screen")
    private WebElement dragDropScreen;

    @Override
    @Step("Waiting the Drag page loading")
    public void waitPageLoad() {
        waitPage(dragDropScreen, this.getClass().getSimpleName());
    }

    @Override
    @Step("Validating the Drag page is loading successfully")
    public void verifyPage() {
        Logs.info(this.getClass(), "Validating the Drag page is loading successfully");
        softAssert.assertTrue(dragDropScreen.isDisplayed(), "The Swipe page is not displayed");
        softAssert.assertAll();
    }
}
