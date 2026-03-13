Feature: Change password

Scenario Outline: Change account password
Given I open Chrome browser to change password
And I login to JPetStore with valid "<username>" and "<password>" combination
When I change my password for "<newpassword>"
Then password should be updated with "<username>" and "<newpassword>"

Examples:
| username | password | newpassword |
| quality2 | 12345678 | 123   |