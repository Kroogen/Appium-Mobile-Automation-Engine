Feature: Lateral Menu Validation
  As a user, I want to navigate through the lateral menu to ensure all core screens are accessible

  Background:
    Given the user in on the "Lateral Menu" screen

  @Smoke @Regression
  Scenario Outline: Verify navigation to "Lateral Menu" options
    When the user selects the "<menu_option>" button from the "Lateral Menu"
    Then the "<expected_element>" should be displayed

    Examples:
      | menu_option | expected_element |
      | Webview     | Webview          |
      | Login       | Login            |
      | Forms       | Forms            |
      | Swipe       | Swipe            |
      | Drag        | Drag             |
      | Permissions | Permissions      |
      | Data        | Data             |

  @Regression
  Scenario Outline: Verify the user can remove elements from the Bottom Menu
    When the user presses over the star icon for "<menu_option>"
    And the user taps outside the "Lateral Menu"
    Then the "Lateral Menu" must close showing the Home screen
    And the "<expected_element>" wont be in the "Navigation Bottom"

    Examples:
      | menu_option | expected_element |
      | Webview     | Webview          |
      | Login       | Login            |
      | Forms       | Forms            |
      | Swipe       | Swipe            |
      | Drag        | Drag             |

  @Regression
  Scenario Outline: Verify the user can add elements from the Bottom Menu
    When the user presses over the star icon for "Webview" option
    And the user presses over the star icon for "<add_option>"
    And the user taps outside the "Lateral Menu"
    Then the "Lateral Menu" must close showing the Home screen
    And the "<expected_element>" must be in the "Navigation Bottom"

    Examples:
      | add_option  | expected_element |
      | Permissions | Permissions      |
      | Data        | Data             |