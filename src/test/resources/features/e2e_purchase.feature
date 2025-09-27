Feature: End-to-End Purchase Flow

  Scenario: Successful product purchase
    Given I am on the login page
    When I login with username "standard_user" and password "secret_sauce"
    Then I see the Products page
    When I add product "Sauce Labs Bolt T-Shirt" to the cart
    Then I should see the product "Sauce Labs Bolt T-Shirt" in the cart
    When I go to the cart
    When I proceed to checkout
    When I enter checkout information "Mass" "Man" "23456"
    Then I should see the order completion message
