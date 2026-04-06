Feature: Sign up
  As a user, I want to validate that the Sign up screen handle credentials correctly

  Background:
    Given the user is on the Sign up screen

  @Smoke @Regression
  Scenario: Verify can sign up with valid email, password and confirmation password
    When the user enters "test@webdriver.io" in the "Email" field
    And the user enters "wellformed" in the "Password" field
    And the user enters "wellformed" in the "Confirm Password" field
    And the user presses the "Sign up" button
    Then should appear a "Signed UP!" message in screen

  @Regression
  Scenario Outline: Validate can't Sign up with wrong email
    When the user enters an invalid "<email>"
    And the user enters "wellformed" in the "Password" field
    And the user enters "wellformed" in the "Confirm Password" field
    And the user presses the "Sign up" button
    Then should appear the error message "Please enter a valid email address"

    Examples:
      | email            |
      | invalid@mail.c   |
      | invalid@mailcom  |
      | invalidemail.com |
      | @email.com       |
      |                  |

  @Regression
  Scenario Outline: Validate can't Sign up with wrong password
    When the user enters "test@webdriver.io" in the "Email" field
    And the user enters a invalid "<password>"
    And the user enters "wellformed" in the "Confirm Password" field
    And the user presses the "Sign up" button
    Then should appear the error message "Please enter at least 8 characters"

    Examples:
      | password  |
      | wellforme |
      | wrong12   |
      | .         |
      |           |

  @Regression
  Scenario Outline: Validate can't Sign up with wrong confirmation password
    When the user enters "test@webdriver.io" in the "Email" field
    And the user enters "wellformed" in the "Password" field
    And the user enters an invalid confirmation "<password>"
    And the user presses the "Sign up" button
    Then should appear the error message "Please enter at least 8 characters"

    Examples:
      | password  |
      | wellforme |
      | wrong12   |
      | .         |
      |           |