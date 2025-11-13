Feature: Multiple test data for Coverfox health insaurance for single person
Scenario Outline: Validate Coverfox health insaurance plans
Given I am on the Home page
When I click on get Started button
When I click on Next button
When I enter the age as "<age>" and click on Next Button
When I enter the pincode as "<pincode>" and Phone Number as "<mobileNo>" and click on Continue button
Then Matching results of Health insaurance plan as "<result>"
Examples:
|age|pincode|mobileNo|result|
|20|411123|7347777777|25|
|25|411873|6666666666|54|
