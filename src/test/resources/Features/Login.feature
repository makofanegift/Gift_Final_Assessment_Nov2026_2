@login
Feature: Login

  @login
  Scenario: Login to Ndosi website
    Given I am on home page
    And I click login button
    And I enter username on the Login page <username>
    And I enter the password on the Login page <password>
    When I click submit button
    Then I should be logged in successfully

