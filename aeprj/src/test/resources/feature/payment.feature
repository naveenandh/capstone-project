Feature: Payment details

  Scenario: Placing order in the webpage
    Given User is navigated to payment page
    And User has to fill the card details
    And User clicks on Pay and then confirm the order
    When The order is placed successfully
    Then Click on continue
