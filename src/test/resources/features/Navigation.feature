Feature: App Navigation
  As a user, I want to navigate through the main menu to ensure all core screens are accessible

  @Smoke
  Scenario Outline: Verify navigation to main menu options
    Given the user is on the "Home" screen
    When the user selects the "<menu_option>" button from the navigation bar
    Then the "<expected_element>" should be displayed
    And the user returns to the "Home" screen

    Examples:
      | menu_option | expected_element |
      | Webview     | Webview          |
      | Login       | Login            |
      | Forms       | Forms            |
      | Swipe       | Swipe            |
      | Drag        | Drag             |