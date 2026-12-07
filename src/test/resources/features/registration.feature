Feature: User Registration

  Scenario: Register a new user successfully
    Given the user is on the registration page
    When the user enters valid registration details
    And submits the registration form
    Then the account should be created successfully
