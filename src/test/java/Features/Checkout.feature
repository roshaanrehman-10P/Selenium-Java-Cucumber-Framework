Feature: Checkout Scenarios

  Background: Successful login with valid credentials
    Given I am on the login page
    When I enter "standard_user" and "secret_sauce"
    And I click on the login button
    Then I should be logged in successfully

  Scenario Outline: Sorting Products
    Given I am on inventory page
    When I sort the products by "<order>"
    Then Products are sorted according to the "<order>"
    When I click side menu on inventory page
    And I click logout button on inventory page
    Then I should be logged out successfully

    Examples:
      | order               |
      | Name (A to Z)       |
      | Name (Z to A)       |
      | Price (low to high) |
      | Price (high to low) |

  Scenario: Add Product to cart
    Given I am on inventory page
    When I add "Sauce Labs Backpack" to the cart
    Then Product is successfully added to the cart
    When I click side menu on inventory page
    And I click logout button on inventory page
    Then I should be logged ot successfully

  Scenario: Checkout Product
    Given I am on checkout page
    When I go to cart
    And I click checkout button
    And I enter "firstName", "lastName" and "postalCode"
    And I click continue button
    And I click finish button
    Then Order is placed successfully
    And I click logout button on checkout page
