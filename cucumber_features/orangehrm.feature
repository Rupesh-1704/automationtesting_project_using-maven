Feature: orangehrm Login
 
  Scenario: Verify orangehrm with valid credentials
   
   Given launched orangehrm login page
   When Enter valid username and password of orangehrm
   And click on orangehrm Login button
   Then orangehrm Redirect to dashboard
