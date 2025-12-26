Feature: Product Scenarios

  Background: Successful login with valid credentials
    Given I am on the login page
    When I enter "standard_user" and "secret_sauce"
    And I click on the login button
    Then I should be logged in successfully

  Scenario Outline: Verify Product Name and Prices
    Given I am on inventory page
    When I click product name "<ProductName>"
    Then I am on product page
    And I verify the Product Name "<ProductName>" and Product Prices "<ProductPrice>"
    And I click on back to products button
    When I click side menu on inventory page
    And I click logout button on inventory page
    Then I should be logged out successfully
    Examples:
      | ProductName                       | ProductPrice |
      | Sauce Labs Backpack               | $29.99       |
      | Sauce Labs Bike Light             | $9.99        |
      | Sauce Labs Bolt T-Shirt           | $15.99       |
      | Sauce Labs Fleece Jacket          | $49.99       |
      | Sauce Labs Onesie                 | $7.99        |
      | Test.allTheThings() T-Shirt (Red) | $15.99       |