@registration
Feature: Registration

  @userRegistration
  Scenario: User registration to Ndosi website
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
