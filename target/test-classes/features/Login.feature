# ─────────────────────────────────────────────────────────────────────────────
# Feature: Login
# Covers TC002_LoginPage.java  (valid login from config)
# ─────────────────────────────────────────────────────────────────────────────

@regression @smoke
Feature: Login

  Background:
    Given User is on the home page

  @TC002
  Scenario: Successful login with valid credentials from config
    When  User clicks on My Account and selects Login
    And   User enters valid credentials from config
    And   User clicks the Login button
    Then  User should be on My Account page
