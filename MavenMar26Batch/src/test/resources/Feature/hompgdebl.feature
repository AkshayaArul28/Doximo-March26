Feature: Verify  the demoblaze home page
Scenario: Verifying the demoblaze login page with valid credentials

Given User is on login page

When User enters the username,password and click the login button

Then User get success message

Scenario: Verify the user entered the homepage
Given User is on home page

 And  user selects product 
  
 Then product should be clicked and opened

Then User get done message
