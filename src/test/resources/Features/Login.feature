Feature: Login

  @sanity
  Scenario: Successful Login with Valid Credentials
    Given User launch browser
    When User Opens URL "http://localhost:3004/"
    And User Enters Email as "admin" and Password as "12345678"
    And Click On Login
    Then Page Title should be "Redmine"
    When User click on Log out link
    Then Page Title should be "Redmine"
    And close browser

  @regression
  Scenario Outline: Login Data Driven
    Given User launch browser
    When User Opens URL "http://localhost:3004/"
    And User Enters Email as "<email>" and Password as "<password>"
    And Click On Login
    Then Page Title should be "Redmine"
    When User click on Log out link
    Then Page Title should be "Redmine"
    And close browser

    Examples:
        | email | password |
        | admin | 12345678 |
        | admin | admin123|