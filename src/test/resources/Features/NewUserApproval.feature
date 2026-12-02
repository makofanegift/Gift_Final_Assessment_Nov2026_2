@newUserApproval
Feature: Newly registered user approval

  Background:
    Given I am on home page
    And I click login button
    And I click on the Sign Up Here hyperlink
    And I enter first Name <firstName>
    And I enter Last Name <lastName>
    And I enter Email <email>
    And I enter password <password>
    And I enter confirm password <confirmPassword>
    And Click on dropdown to select group
    When I click Create Account button
    Then I should see Registration submitted successfully popup screen
    And I enter username on the Login page <username>
    And I enter the password on the Login page <password>
    When I click submit button
    Then I should be logged in successfully

  @newUserApproval
  Scenario: Newly registered user approval to Ndosi website
    Given I am on logged-in admin dashboard
    And I click menu button
    And I click the Admin Panel button
    And I click on Approval button
    And I search for the new user email
    When I click on the Approve button
    Then I should be successfully approved the new user