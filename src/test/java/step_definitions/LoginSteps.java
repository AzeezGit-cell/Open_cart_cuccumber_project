package step_definitions;

import io.cucumber.java.en.*;
import org.testng.Assert;
import page_objects.Home_Page;
import page_objects.Login_Page;
import page_objects.My_Account_Page;
import test_base.ScenarioContext;

public class LoginSteps {

    private final ScenarioContext context;
    private Home_Page     homePage;
    private Login_Page    loginPage;
    private My_Account_Page myAccountPage;

    public LoginSteps(ScenarioContext context) {
        this.context = context;
    }

    // ─── Shared navigation step (reused by multiple scenarios) ─────────────────

    @When("User clicks on My Account and selects Login")
    public void user_navigates_to_login() {
        homePage = new Home_Page(context.getDriver());
        homePage.clickMyAccount();
        context.logger.info("Clicked My Account");
        homePage.clickLogin();
        context.logger.info("Clicked Login");
        loginPage = new Login_Page(context.getDriver());
    }

    // ─── Login with config credentials ─────────────────────────────────────────

    @When("User enters valid credentials from config")
    public void user_enters_valid_credentials_from_config() {
        loginPage.enterEmail(context.p.getProperty("email"));
        loginPage.enterPassword(context.p.getProperty("password"));
        context.logger.info("Entered credentials from config");
    }

    @And("User clicks the Login button")
    public void user_clicks_login_button() {
        loginPage.clickLogin();
        context.logger.info("Clicked Login button");
    }

    @Then("User should be on My Account page")
    public void user_should_be_on_my_account_page() {
        myAccountPage = new My_Account_Page(context.getDriver());
        boolean displayed = myAccountPage.isMyAccountHeadingDisplayed();
        context.logger.info("My Account heading displayed: " + displayed);
        Assert.assertTrue(displayed, "My Account page heading was not visible");
    }

    // ─── Login with inline credentials (DDT scenarios) ─────────────────────────

    @When("User enters email {string} and password {string}")
    public void user_enters_email_and_password(String email, String password) {
        loginPage.enterEmail(email.trim());
        loginPage.enterPassword(password.trim());
        context.logger.info("Entered email: " + email);
    }

    @Then("login should be {string}")
    public void login_should_be(String expectedResult) {
        myAccountPage = new My_Account_Page(context.getDriver());
        boolean status = myAccountPage.isMyAccountHeadingDisplayed();
        context.logger.info("Expected: " + expectedResult + " | Actual login success: " + status);

        if (expectedResult.equalsIgnoreCase("Valid")) {
            Assert.assertTrue(status,
                    "Expected successful login but My Account page was not displayed");
            myAccountPage.clickLogout(); // cleanup after valid login
        } else if (expectedResult.equalsIgnoreCase("Invalid")) {
            Assert.assertFalse(status,
                    "Expected login to fail but My Account page was displayed");
        } else {
            Assert.fail("Unrecognised expected result value: " + expectedResult);
        }
    }
}
