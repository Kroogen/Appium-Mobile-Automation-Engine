Feature: Login
  As a user, I want to validate that the Login screen handle credentials correctly

  Background:
    Given the user is on the "Login" screen

  @Smoke @Regression
  Scenario: Verify can login with valid mail and password
    When the user enters "test@webdriver.io" in the "Email" field
    And the user enters "wellformed" in the "Password" field
    And the user presses the "Login" button
    Then should appear a Success message in screen

  @Regression
  Scenario Outline: Validate can't login with wrong email
    When the user enters an invalid login "<email>"
    And the user enters "wellformed" in the "Password" field
    And the user presses the "Login" button
    Then should appear the error message "Please enter a valid email address"

    Examples:
      | email            |
      | invalid@mail.c   |
      | invalid@mailcom  |
      | invalidemail.com |
      | @email.com       |
      |                  |

  @Regression
  Scenario Outline: Validate can't login with wrong password
    When the user enters "test@webdriver.io" in the "Email" field
    And the user enters a invalid login "<password>"
    And the user presses the "Login" button
    Then should appear the error message "Please enter at least 8 characters"

    Examples:
      | password |
      | wrong12  |
      | .        |
      |          |
