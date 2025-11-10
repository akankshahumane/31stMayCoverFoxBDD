Feature: Gmail login page
Scenario: Validating the gmail login page
Given I am on Gmail login page
When I enter username and password and click on login button
|username|password|
|test123|1234566|
|test456|45678977|
Then I navigate to inbox of gmail

 