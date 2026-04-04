package com.mario.automation.pages;

import com.mario.automation.utils.Logs;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.qameta.allure.Step;
import org.openqa.selenium.WebElement;

public class LoginPage extends BasePage {

    @AndroidFindBy(accessibility = "Login-screen")
    private WebElement loginScreen;

    @Override
    @Step("Waiting the Login Page loading")
    public void waitPageLoad() {
        waitPage(loginScreen, this.getClass().getSimpleName());
    }

    @Override
    @Step("Validating the Login page is loading successfully")
    public void verifyPage() {
        Logs.info(this.getClass(), "Validating the Login page is loading successfully");
        softAssert.assertTrue(loginScreen.isDisplayed(), "The Login page is not displayed");
        softAssert.assertAll();
    }
}
