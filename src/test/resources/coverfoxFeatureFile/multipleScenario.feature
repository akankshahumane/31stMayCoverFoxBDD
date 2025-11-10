Feature: Coverfox Insaurance plans 
Scenario: TC01: Validating Coverfox Health Insaurance plan for single person
Given I am on the Home page
When I click on get Started button
When I click on Next button
When I enter the age and click on Next Button
When I enter the pincode as "441601" and Phone Number as "8888888888" and click on Continue button
Then Matching results of Health insaurance plan as "48"
 
Scenario: TC01: Validating the Coverfox Car Insaurance plans
Given I am on the Home page
When I enter the Valid RTO number and click on view quotes button
When I enter the valid details and click on view quotes button
Then Matching results of Insaurance plans should be displayed

Scenario: TC03: Validating the Coverfoc Bike Insaurance Plans
Given I am on the Home page
When I enter the Valid RTO number and click on view quotes button
When I enter the valid details and click on view quotes button
Then Matching results of Insaurance plans should be displayed


