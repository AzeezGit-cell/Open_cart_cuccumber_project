package step_definitions;

import io.cucumber.java.en.*;
import org.testng.Assert;
import page_objects.Account_Registration_Page;
import page_objects.Home_Page;
import test_base.ScenarioContext;

public class AccountRegistrationSteps {

    private final ScenarioContext context;
    private Home_Page homePage;
    private Account_Registration_Page registrationPage;

    public AccountRegistrationSteps(ScenarioContext context) {
        this.context = context;
    }

    // ─── Navigation ────────────────────────────────────────────────────────────

    @Given("User is on the home page")
    public void user_is_on_home_page() {
        homePage = new Home_Page(context.getDriver());
        context.logger.info("User is on the home page");
    }

    @When("User clicks on My Account and selects Register")
    public void user_navigates_to_register() {
        homePage.clickMyAccount();
        context.logger.info("Clicked on My Account");
        homePage.clickRegister();
        context.logger.info("Clicked on Register");
        registrationPage = new Account_Registration_Page(context.getDriver());
    }

    // ─── Form filling ──────────────────────────────────────────────────────────

    @When("User fills in the registration form with valid random data")
    public void user_fills_registration_form_with_random_data() {
        String password = context.randomAlphaNumeric();
        context.setSavedPassword(password);

        registrationPage.setFirstName(context.randomString().toUpperCase());
        registrationPage.setLastName(context.randomString().toUpperCase());
        registrationPage.setEmail(context.randomString() + "@gmail.com");
        registrationPage.setTelephone(context.randomNumber());
        registrationPage.setPassword(password);
        registrationPage.setConfirmPassword(password);
        context.logger.info("Registration form filled with random data");
    }

    @And("User agrees to the Privacy Policy")
    public void user_agrees_to_privacy_policy() {
        registrationPage.checkPrivacyPolicy();
        context.logger.info("Privacy policy checked");
    }

    @And("User clicks the Continue button")
    public void user_clicks_continue() {
        registrationPage.clickContinue();
        context.logger.info("Clicked Continue");
    }

    // ─── Assertion ─────────────────────────────────────────────────────────────

    @Then("User should see the account created confirmation message")
    public void user_should_see_account_created_message() {
        String confirmMsg = registrationPage.getConfirmationMessage();
        context.logger.info("Confirmation message: " + confirmMsg);
        Assert.assertEquals(confirmMsg, "Your Account Has Been Created!",
                "Registration confirmation message mismatch");
    }
}
