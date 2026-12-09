@makeUserAnAdmin
Feature: Make a user an admin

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
    And I click menu button
    And I click the Admin Panel button
    And I click on Approval button
    And I search for the new user email
    When I click on the Approve button
    Then I should be successfully approved the new user


  @makeUserAnAdmin
  Scenario: Make a user an admin to Ndosi website
    Given User has an approved account to login on Ndosi website
    And I click Users on the Admin Panel
    And I search for the user email to be made an admin user
    And I select the Admin option from the dropdown under Roles
    When I select OK to accept to changing user to an admin role
    Then I should select OK to accept user role has been changed successfully
    And I click on the Back to Website button
    And I click on Menu from dashboard
    And I click on Logout button
    When I accept popup confirmation to logout
    Then I should be back on Home page

    And I click login button
    And I enter the registered user email on the Login Page
    And I enter the registered user password on the Login Page
    When I click submit button
    Then I should be logged in successfully
    And I should see the Admin Panel option on the dashboard

