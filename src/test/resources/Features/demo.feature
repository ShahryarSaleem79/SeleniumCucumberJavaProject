@invalidlogin
Feature: Verify error message is displaying when user enters invalid credentials

  Scenario:
    Given user navigates on login page
    And user enters invalid username and password
    Then user clicks on login button
    Then user get an error
