Feature: Create new account

Scenario Outline: Create new user account
Given I open Chrome browser to register
And I go to JPetStore register page
When I fill registration form with "<username>", "<password>", "<firstName>", "<lastName>", "<email>", "<phone>", "<address1>", "<city>", "<state>", "<zip>", "<country>", "<languagePreference>", "<favouriteCategoryId>"
Then account should be created successfully

Examples:
  | username        | password      | firstName    | lastName   | email               	 | phone       | address1      	| city    | state | zip    | country | languagePreference 	| favouriteCategoryId 	|
  | testuser1       | newpassword1  | John   	  | Doe    	   | john.doe@example.com    | 1234567890   | 123 Street		| Calgary | AB    | T335S4 | Canada  | english 				| FISH  				  	|
  | testuser2       | 11223344      | Jane    	  | Smith      | jane.smith@example.com  | 9876543210   | 456 Avenue 		| Calgary | AB    | T3E5S4 | Canada  | japanese 				| DOGS  					|
  | testuser3       | @new89        | Bob    	  | Brown      | bob.brown@example.com   | 5555555555   | 789 Road  	 	| Calgary | AB    | TTE5S4 | Canada  | english 				| REPTILES 				|
  