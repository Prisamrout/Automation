Feature: Login page Feature

  Scenario: Login Page title
    Given User is on Login Page
    When User gets the title of the page
    Then Page title should be "actiTIME -  Login"

  Scenario: Forgot Password link
    Given User is on Login Page
    Then Forgot your password link should be displayed

  Scenario: Login with valid credentials
    Given User is on Login Page
    When User enters username "ppsam1225@gmail.com"
    And User enters password  "ppsam@1234"
    And User clicks on login button
    Then User should be navigated to the home page
    And Page title should be "actiTIME -  Login"
