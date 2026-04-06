Feature: Drag Screen Interaction

  Background:
    Given the user starts with the "Drag" screen visible

  @Smoke @Regression
  Scenario: Verify a single piece can be dragged to the correct spot
    When the user drags the first puzzle piece to its matching square in the grid
    Then the piece should snap into the grid
    And the piece should remain there

  @Regression
  Scenario: Verify a piece returns when dropped in the wrong spot
    When the user drags the first puzzle piece to the middle spot in the grid
    Then the piece should back to its original position at the bottom of the screen

  @Regression
  Scenario: Verify successful completion of the puzzle
    When the user drags each piece to its specific spot
    Then a "Congratulations" message should appear
    And a "Retry" button should appear

  @Regression
  Scenario: Verify the "Retry" functionality
    Given the user already solved the puzzle
    When the user presses the "Retry" button
    Then all puzzle pieces should dissapear from the grid and return at the starting area at the bottom