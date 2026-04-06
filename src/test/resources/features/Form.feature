Feature: Forms Screen Interactions
  As a user, I want to validate that the Forms screen components respond correctly to interactions.

  Background:
    Given the user is on the "Forms" screen

  @Smoke @Regression
  Scenario: Verify input field mirroring
    When the user enters "Testing 123" in the "Input field"
    Then the "You have typed" display should show "Testing 123"

  @Smoke @Regression
  Scenario: Verify switch toggle state functionality
    When the user taps the "Switch" component
    Then the switch text should change to "Click to turn the switch Off"

  @Smoke @Regression
  Scenario: Verify dropdown contains all expected options
    When the user taps the "Dropdown" element
    Then the following options should be visible:
      | webdriver.io is awesome |
      | Appium is awesome       |
      | This app is awesome     |

  @Regression
  Scenario: Verify selecting an option from the dropdown
    When the user taps the "Dropdown" element
    And the user selects the "Appium is awesome" option
    Then the "Dropdown" element should display "Appium is awesome"

  @Smoke @Regression
  Scenario: Verify the Active button triggers a popup
    When the user taps the "Active" button
    Then a popup with the message "This button is active" should be displayed

  @Smoke @Regression
  Scenario: Verify the Inactive button does not trigger action
    When the user taps the "Inactive" button
    Then no alert or popup should be displayed