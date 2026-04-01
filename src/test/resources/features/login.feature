Feature: Login Functionality

  @test1
  Scenario: Valid Login
    Given user is on login page
    When user login with valid credentials
    Then user should see success message
  @test
  Scenario: InValid Login
    Given user is on login page
    When user login with valid credentials
    Then user should see success message
  @test1
  Scenario: Login Test
    Given user is on login page
    When user login with valid credentials
    Then user should see success message

