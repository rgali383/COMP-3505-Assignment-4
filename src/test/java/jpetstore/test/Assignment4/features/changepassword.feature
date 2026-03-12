Feature: Change password

Scenario: Change account password
Given I open Chrome browser
And I login to JPetStore
When I change my password
Then password should be updated