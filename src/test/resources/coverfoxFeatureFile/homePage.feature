Feature: Health insaurance
Scenario: Validating the Coverfox health Insaurance for single person
Given I am on the Home page
When I click on get Started button
And I click on Next button
And I enter the age as "25" and click on Next Button
And I enter the pincode as "441601" and Phone Number as "8888888888" and click on Continue button
Then Matching results of Health insaurance plan as "48"

Scenario: Validating coverfox Address Details page error messages
Given I am on the Home page
When I click on get Started button
And I click on Next button
And I enter the age as "25" and click on Next Button
And I click on Continue Button
Then Validate Error Message should displayed

Scenario: Validate coverfox plans for car and bike insurance
Given a precondition is valid
When an action is performen
Then something should be asserted