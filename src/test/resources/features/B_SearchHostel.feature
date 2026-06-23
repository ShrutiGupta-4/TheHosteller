@searchhostel

Feature: Search Hostel

Scenario: Search hostel with destination and dates

Given user is on The Hosteller home page
When user selects destination "Delhi"
And user selects check in date
And user selects check out date
And user clicks Book Now
Then hostel search results are displayed