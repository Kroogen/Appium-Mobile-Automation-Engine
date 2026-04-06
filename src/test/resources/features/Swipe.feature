Feature: Swipe Screen Interactions

  Background:
    Given the user starts with the "Swipe" screen in the "FULLY OPEN SOURCE" visible

  @Smoke @Regression
  Scenario: Verify horizontal swipe functionality to the "Next" card
    When the user performs a swipe gesture from right to left on the card area
    Then the second card "GREAT COMMUNITY" should now be displayed on the screen

  @Regression
  Scenario: Verify the swipe functionality to Backward
    Given the user is with the second card "GREAT COMMUNITY" visible
    When the user performs a swipe gesture from left to right on the card area
    Then the first card "FULLY OPEN SOURCE" should be visible

  @Regression
  Scenario: Verify swiping to the end of the carousel
    When the user performs five swipes to the "Next" card
    Then the last card "COMPATIBLE" should be visible

  @Regression
  Scenario Outline: Verify the horizontal swipe functionality
    Given the user is with the "SUPPORT VIDEOS" screen visible
    When the user performs "<time>" swipes gesture to the "<direction>" on the card area
    Then the card "<expected_card_title>" should be visible

    Examples:
      | times | direction | expected_card_title |
      | 1     | left      | JS.FOUNDATION       |
      | 2     | left      | GREAT COMMUNITY     |
      | 1     | right     | EXTENDABLE          |
      | 2     | right     | COMPATIBLE          |

  @Smoke @Regression
  Scenario: Verify vertical scroll
    When the user performs a scroll gesture from bottom to top on the screen
    Then the text "You found me!!!" should be visible at the bottom of the screen