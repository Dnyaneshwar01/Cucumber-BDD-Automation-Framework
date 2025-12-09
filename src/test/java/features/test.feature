Feature: MP Search Mutliple Company using Data Table

  @Test
  Scenario: Search company with filter
    Given Setup the browser
    And User logged in to marketplace with "<Buyer>" user
    And User search the company and validate following orgs
      |Vendor|JB Industries|
      |Buyer |Asite STD|
    And Logout form marketplace