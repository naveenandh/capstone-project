Feature: cart in the automationwebpage

  Scenario: adding product to cart
  
    And user clicks on Click here to buy products
    When user is navigated to the products window
    And select a product
    When user clicks on Add to cart option
    Then product is Added to the cart
    Then user navigate to cart and proceed
