Feature: Login functionality; user can login, add item to cart, continue shopping and logout

  Scenario: User can login
    Given user is on login page
    When user inputs username "standard_user"
    And user inputs password "secret_sauce"
    And user click on login
    Then user is logged in

  Scenario: User can add items to cart
    Given user is on home page "standard_user" "secret_sauce"
    When user click on Sauce Labs Bike Light add to cart button
    Then item is added to shopping cart

  Scenario: User can check added items in shopping cart
    Given user is on home page "standard_user" "secret_sauce"
    When user click on Sauce Labs Bike Light add to cart button
    And user click on shopping cart button
    Then user is redirected to the cart page
    And added item in the cart is listed

  Scenario: User can continue shopping
    Given user is on cart page "standard_user" "secret_sauce"
    When user click on continue shopping button
    Then user is redirected to home page

  Scenario: User can Logout
    Given user is on home page "standard_user" "secret_sauce"
    When user click on burger button
    And click on logout button on side bar
    Then user is logged out








