@runAppiumTests
Feature: Check my moldcell application functionality

  As a my moldcell user
  I want the unauthenticated application screens to work correctly
  So that I can log in or recover access to my account

  @positiveTest
  Scenario: Key login screen elements are displayed
    Given the user is on the "moldcell" app login screen
    Then the phone number or email input is displayed
    And the password input is displayed
    And the login button is displayed
    And the registration button is displayed
    And the password recovery link is displayed
    And the terms and conditions link is displayed

  @negativeTest
  Scenario: Submit password recovery with an empty username
    Given the user is on the "moldcell" app login screen
    When the user opens password recovery
    And the user submits password recovery with an empty username
    Then the validation message "Nu ai introdus parola." is displayed
