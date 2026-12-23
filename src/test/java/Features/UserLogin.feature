Feature: User Login

  Scenario Outline: Validate that user is able to login using the valid credentials
  Given User navigates to the valid "<URL>"
    When User enters the "<username>" and "<password>"
    Then User should be able to see the homepage

    Examples:
    |URL                        | username      | password     |
    |https://www.saucedemo.com  | standard_user | secret_sauce |