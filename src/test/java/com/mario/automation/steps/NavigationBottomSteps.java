package com.mario.automation.steps;

import com.mario.automation.pages.*;
import com.mario.automation.utils.Logs;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class NavigationBottomSteps {

    private final NavigationBottomPage navigationBottomPage = new NavigationBottomPage();
    private final MainPage mainPage = new MainPage();
    private BasePage page;

    @Given("the user is on the \"Home\" screen")
    public void theUserIsOnTheHomeScreen() {
        mainPage.waitPageLoad();
    }

    @When("the user selects the {string} button from the navigation bar")
    public void theUserSelectsTheButtonFromTheNavigationBar(String menuOption) {
        switch (menuOption) {
            case "Webview":
                navigationBottomPage.clickWebviewButton();
                page = new WebPage();
                break;
            case "Login":
                navigationBottomPage.clickLoginButton();
                page = new LoginPage();
                break;
            case "Forms":
                navigationBottomPage.clickFormsButton();
                page = new FormsPage();
                break;
            case "Swipe":
                navigationBottomPage.clickSwipeButton();
                page = new SwipePage();
                break;
            case "Drag":
                navigationBottomPage.clickDragButton();
                page = new DragPage();
                break;
        }
        page.waitPageLoad();
    }

    @Then("the {string} should be displayed")
    public void theExpectedElementShouldBeDisplayed(String expectedElement) {
        Logs.info(this.getClass(), "The expected element is: " + expectedElement);
        page.verifyPage();
    }

    @And("the user returns to the \"Home\" screen")
    public void theUserReturnsTheHomeScreen() {
        Logs.info(this.getClass(), "The user returns to the home screen");
        navigationBottomPage.clickHomeButton();
        page = new MainPage();
        page.waitPageLoad();
        page.verifyPage();
    }
}
