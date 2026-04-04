package com.mario.automation.pages;

import com.mario.automation.utils.Logs;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.qameta.allure.Step;
import org.openqa.selenium.WebElement;

public class NavigationBottomPage extends BasePage {

    @AndroidFindBy(accessibility = "Home")
    private WebElement homeButton;

    @AndroidFindBy(accessibility = "Webview")
    private WebElement webviewButton;

    @AndroidFindBy(accessibility = "Login")
    private WebElement loginButton;

    @AndroidFindBy(accessibility = "Forms")
    private WebElement formsButton;

    @AndroidFindBy(accessibility = "Swipe")
    private WebElement swipeButton;

    @AndroidFindBy(accessibility = "Drag")
    private WebElement dragButton;

    @AndroidFindBy(accessibility = "Menu")
    private WebElement menuButton;

    @Override
    @Step("Waiting the Navigation Buttons Bar loading")
    public void waitPageLoad() {
        waitPage(homeButton, this.getClass().getSimpleName());
    }

    @Override
    @Step("Validating the Navigation Buttons Bar loads successfully")
    public void verifyPage() {
        Logs.info(this.getClass(), "Validating the Navigation Buttons Bar is loading successfully");
        softAssert.assertTrue(homeButton.isDisplayed(), "Home Button is not Displayed");
        softAssert.assertTrue(webviewButton.isDisplayed(), "Webview Button is not Displayed");
        softAssert.assertTrue(loginButton.isDisplayed(), "Login Button is not Displayed");
        softAssert.assertTrue(formsButton.isDisplayed(), "Forms Button is not Displayed");
        softAssert.assertTrue(swipeButton.isDisplayed(), "Swipe Button is not Displayed");
        softAssert.assertTrue(dragButton.isDisplayed(), "Drag Button is not Displayed");
        softAssert.assertTrue(menuButton.isDisplayed(), "Menu Button is not Displayed");
        softAssert.assertAll();
    }

    @Step("Clicking the Home Button in the Navigation Buttons Bar")
    public void clickHomeButton() {
        Logs.info(this.getClass(), "Clicking the Home Button in the Navigation Buttons Bar");
        click(homeButton);
    }

    @Step("Clicking the WebView Button in the Navigation Buttons Bar")
    public void clickWebviewButton() {
        Logs.info(this.getClass(), "Clicking the WebView Button in the Navigation Buttons Bar");
        click(webviewButton);
    }

    @Step("Clicking the Login Button in the Navigation Buttons Bar")
    public void clickLoginButton() {
        Logs.info(this.getClass(), "Clicking the Login Button in the Navigation Buttons Bar");
        click(loginButton);
    }

    @Step("Clicking the Forms Button in the Navigation Buttons Bar")
    public void clickFormsButton() {
        Logs.info(this.getClass(), "Clicking the Forms Button in the Navigation Buttons Bar");
        click(formsButton);
    }

    @Step("Clicking the Swipe Button in the Navigation Buttons Bar")
    public void clickSwipeButton() {
        Logs.info(this.getClass(), "Clicking the Swipe Button in the Navigation Buttons Bar");
        click(swipeButton);
    }

    @Step("Clicking the Drag Button in the Navigation Buttons Bar")
    public void clickDragButton() {
        Logs.info(this.getClass(), "Clicking the Drag Button in the Navigation Buttons Bar");
        click(dragButton);
    }

    @Step("Clicking the Menu Button in the Navigation Buttons Bar")
    public void clickMenuButton() {
        Logs.info(this.getClass(), "Clicking the Menu Button in the Navigation Buttons Bar");
        click(menuButton);
    }

}
