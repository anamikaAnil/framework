Feature: Login page feature

Scenario: Login page title
Given user is on login page
When user gets the title of the home page
Then page title should be "Swag Labs"

Scenario: Login with correct cradentials
Given user is on login page
When user enters username "standard_user"
And user enters password "secret_sauce"
And click on login button