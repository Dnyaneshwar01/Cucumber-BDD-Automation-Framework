Feature: Amazon login, product search, cart and logout functionality
  As an Amazon user
  I want to login, search products, manage cart, and logout
  So that I can purchase products successfully

  Background:
    Given I navigate to Amazon application
    And I am on the Amazon home page
    When I click on Sign In
    Then I should see the Sign In page
    And I login with valid credentials

  @P1Test
  Scenario: Login, manage cart, and logout successfully
    Then I should be logged in successfully
    And I clear cart items if any
    When I navigate to Electronics > Headphones
    Then the headphones list should be displayed
    And I add the first available headphone to the cart
    When I search for product "MacBook Pro"
    And I add the second available product to the cart
    Then I open the cart
    And I remove the headphone from the cart
    And I update the MacBook Pro quantity to one
    When I proceed to checkout
    And I sign out
    Then I should be logged out and redirected to the Sign In page

  @P1Test
  Scenario Outline: Search different products after login
    Then I should be logged in successfully
    When I search for product "<product>"
    Then the search results for "<product>" should be displayed

    Examples:
      | product   |
      | laptops   |
#      | pendrive  |
#      | led tv    |
