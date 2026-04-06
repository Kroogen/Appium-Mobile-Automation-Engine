Feature: Web Screen Interaction

  Background:
    Given the user starts with the "Web" screen visible

  @Regression
  Scenario: Verify the buttons of the Web screen
    When the user scrolls down the page
    Then the following buttons should be visible
      | Get Started      |
      | Why WebdriverIO? |
      | View in GitHub   |
      | Watch on YouTube |

  @Regression
  Scenario: Verify the Hamburger Menu Open and Close
    When the user presses in the Hamburger Menu
    And the user presses in the "X" button
    Then the screen should keep the "Web" screen

  @Regression
  Scenario: Verify the Docs option in the Hamburger Menu
    When the user presses in the Hamburger Menu
    And the user presses in the "Docs" button
    Then the screen must show the "Getting Started" title
