Feature: home page testing

  Scenario: login with invalid details
    Given user opens the browser
    And user enter the invalidemail and invalidpassword
    When user click on the login button
    Then user not able to login printing invalid message

  Scenario: singup with already registered details
  
    Given user opens the browser
    And Verify New User Signup! is visible
    When Enter name and already registered email address
    And Click Signup button
    Then Verify error Email Address already exist! is visible

  Scenario: validating with valid details
    Given user opens the browser
    And user enter the validemail and validpassword
    When user click on the login button
    Then user should be redirected to the account dashboard
