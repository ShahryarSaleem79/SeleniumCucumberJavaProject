Feature: Feature to testlogin functionality for Parabank application

 @smoketest
  Scenario: check login is successful with valid credentials
    Given user is on login page
    When user enters username and password
    And clicks on login button
    Then user navigates to homepage
    

 
