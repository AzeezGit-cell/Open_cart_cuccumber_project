# ─────────────────────────────────────────────────────────────────────────────
# Feature: Login DDT
# Equivalent to TC003_LoginDDT.java — uses Scenario Outline instead of
# @DataProvider so data stays readable in the feature file itself.
# For larger datasets the Examples table can be replaced by an external CSV/XLS
# loader (see DataProviders utility).
# ─────────────────────────────────────────────────────────────────────────────

@datadriven @regression
Feature: Login Data Driven Testing

  Background:
    Given User is on the home page

  @TC003
  Scenario Outline: Login with <email> - expected <expectedResult>
    When  User clicks on My Account and selects Login
    And   User enters email "<email>" and password "<password>"
    And   User clicks the Login button
    Then  login should be "<expectedResult>"

    Examples:
      | email                    | password       | expectedResult |
      | azeez12333@gmail.com     | __Aa__@849984  | Valid          |
      | invalid@example.com      | wrongpassword  | Invalid        |
      | notregistered@test.com   | Test@1234      | Invalid        |
