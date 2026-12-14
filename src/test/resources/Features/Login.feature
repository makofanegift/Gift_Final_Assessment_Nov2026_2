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


  @loginFromDb
  Scenario: Login with a previously registered and approved user
    Given I am on home page
    And I click login button
    And I enter the registered user email on the Login Page
    And I enter the registered user password on the Login Page
    When I click submit button
    Then I should be logged in successfully


