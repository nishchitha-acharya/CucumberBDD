Feature: To test login functioanlity

  Scenario Outline: Login with credential
    Given user is on login page
    When user enters "<email>" and "<password>"
    And user clicks on login button
    And user quit driver

    Examples: 
      | email            | password    |
      | anushaassss690@gmail.com | Welcome@123 |
