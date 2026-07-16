Feature: Login

  Scenario: Successful login
    Given app is launched
    When I login with username "user" and password "pass"
    Then I should see the home screen
