Feature: Test the MakeMyTrip WebApplication

  Background:
    And User navigated towards Make My Trip page

  Scenario: Login to Make My Trip
    When User closes the Pop up
    Then User displayed with home page
    When User clicks on Bus Tab
    Then User clicks the From box
    And User selects the departure location
    And User selects the arrival location
    Then User selects the travel date
    And User clicks on search button
    Then User selects filters as AC and Sleeper
    And User clicks on single checkbox
    Then User selects the Pick up Location
    And User selects the Pick up time
    Then User selects the travels
    And User selects the drop point
    And User selects the drop time
    Then User checks the ticket price amounts
    And User Selects the cheap price and select seats
    And User selects the boarding area
    And User selects the destination area
    Then User clicks on continue
    And User enters travellers details
    And User enters travellers contact details
    And User selects the their state
    Then User clicks on confirm check box
    And User clicks on Continue button
    Then User confirms the navigation towards payment page




