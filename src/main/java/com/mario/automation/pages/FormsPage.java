package com.mario.automation.pages;

import com.mario.automation.utils.Logs;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.qameta.allure.Step;
import org.openqa.selenium.WebElement;

public class FormsPage extends BasePage {

    @AndroidFindBy(accessibility = "Forms-screen")
    private WebElement formsScreen;

    @Override
    @Step("Waiting the Forms page loading")
    public void waitPageLoad() {
        waitPage(formsScreen, this.getClass().getSimpleName());
    }

    @Override
    @Step("Validating the Forms page is loading successfully")
    public void verifyPage() {
        Logs.info(this.getClass(), "Validating the Forms page is loading successfully");
        softAssert.assertTrue(formsScreen.isDisplayed(), "The Forms page is not displayed");
        softAssert.assertAll();
    }
}
