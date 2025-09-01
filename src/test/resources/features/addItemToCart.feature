Feature: Cart

  Scenario: Add an item into cart
    Given User is on Home Page
    When User clicks on Login icon
    And User enters valid data
    And User clicks on Anmelden button
    When User selects the first category
    And User selects the first item from list
    And User clicks on In den Warenkorb button
    And User enters his Postleitzahl in required field
    Then User verifies the item is added into his cart

