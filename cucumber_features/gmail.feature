Feature: Gmail Login

  Scenario: Verify login successful when user enter valid email and password

    Given User should create the account on gmail.com
    When launch gmail.com, 
    And enter email and password, 
    And click on login button
    Then login should be succesful

