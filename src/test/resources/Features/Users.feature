Feature: Users

  Background: Below are the common steps for each scenario
    Given User launch browser
    When User Opens URL "http://localhost:3004/"
    And  User Enters Email as "admin" and Password as "12345678"
    And  Click On Login
    Then User can view Home Page
    When User click on Administration
    And  Click on User

  @sanity
  Scenario: Add new User
    And  Click on Add New User
    Then Admin can view Add new User Page
    When Admin Enter User Information
    And  Click on Save Button
    Then Admin can view confirmation message "created"
    And  close browser

  @regression
  Scenario: Search Customer By EmailID
    And Enter User Email ID
    And Click on Apply Button
    Then User should found email in the search table
    And close browser