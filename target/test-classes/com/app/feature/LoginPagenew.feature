@adactin
Feature: Booking the hotel in adactin app
  
  Scenario: Validate the correct username and password
     Given Load the browser "Chrome"
    And Load the URL "https://adactinhotelapp.com/"
    When Enter the username  "sudhaRajesh"
    And Enter the password  "5GZQ5R"
     And click the login button 
        
    Scenario: select the search Hotel Locations
    	When select the location  "Sydney"
		And select the hotels  "Hotel Creek"
		And select the room type  "Standard"
		And select the NoofRooms  "1 - One"
		And select the checkindate  "08/10/2025"
		And select the Checkoutdate  "09/10/2025"
		And select the adultroom  "2 - Two"
		And select the Childroom  "1 - One"
		And click the search botton
		
	Scenario: Validate the select Hotel
		When Click the radio button
		And  click the searchhotel button
		
	Scenario: Validate the book Hotel Location
    		When Enter the first name  "sudha"
    	And  Enter the last name  "jayaraj"
    	And Enter the address  "no5, pattabiram"
    	And Enter the cc number  "1234122345678234"
    	And Enter the cc type  "VISA"
    	And Enter the expiry month  "March"
    	And Enter the expiry year  "2026"
		And Enter ccv number  "786"
		Then Click the book now button