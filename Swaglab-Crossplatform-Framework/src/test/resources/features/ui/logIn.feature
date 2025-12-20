#Author: ritwik & aritra
#Keywords Summary :
@Reg
Feature: Log In
  I want to test LogIn in SauseDemo Application

  @LogIn
  Scenario: Log In Successfully
    Given User is in LogIn page 
    And User enter correct username and password
    When User Click the login Button
    Then User succesfuly loged in and landed to home page
    
