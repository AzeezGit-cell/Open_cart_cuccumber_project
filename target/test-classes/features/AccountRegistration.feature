# ─────────────────────────────────────────────────────────────────────────────
# Feature: Account Registration
# Equivalent to TC001_AccountRegistration.java
# ─────────────────────────────────────────────────────────────────────────────

@regression @smoke
Feature: Account Registration

  Background:
    Given User is on the home page

  @TC001
  Scenario: Successful account registration with random valid data
    When  User clicks on My Account and selects Register
    And   User fills in the registration form with valid random data
    And   User agrees to the Privacy Policy
    And   User clicks the Continue button
    Then  User should see the account created confirmation message
