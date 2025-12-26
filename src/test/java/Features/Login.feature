Feature: Login Scenarios

  Scenario Outline: Unsuccessful login with invalid credentials
    Given I am on the login page
    When I enter "<username>" and "<password>"
    And I click on the login button
    Then I should see an error message indicating "<error>"

    Examples:
      | username        | password     | error                                                                     |
      | locked_out_user | secret_sauce | Epic sadface: Sorry, this user has been locked out.                       |
      | standrd_user    | secret_sauce | Epic sadface: Username and password do not match any user in this service |

  Scenario Outline: Successful login with valid credentials
    Given I am on the login page
    When I enter "<username>" and "<password>"
    And I click on the login button
    Then I should be logged in successfully
    When I am on inventory page
    And I click side menu on inventory page
    And I click logout button on inventory page
    Then I should be logged out successfully

    Examples:
      | username                | password     |
      | standard_user           | secret_sauce |
      | performance_glitch_user | secret_sauce |