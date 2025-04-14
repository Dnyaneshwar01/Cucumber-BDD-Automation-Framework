Feature: MP Search Company

  @MP
  Scenario Outline: Search company with filter
    Given Setup the browser
    And User logged in to marketplace with "<Buyer>" user
    Then User search the company and validate it
    And Logout form marketplace

    Examples:
      |Buyer|
      |asitestd@outlook.com|