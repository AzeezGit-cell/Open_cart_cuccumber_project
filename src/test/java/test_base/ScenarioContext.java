package test_base;

import org.openqa.selenium.WebDriver;

/**
 * ScenarioContext is injected by PicoContainer into every step-definition class
 * and into Hooks.  It carries the WebDriver and any test-scoped state across steps.
 */
public class ScenarioContext extends Base_Class {

    // ── Driver accessor ────────────────────────────────────────────────────────
    public WebDriver getDriver() {
        return driver;
    }

    // ── Scenario-level data shared between step classes ────────────────────────
    private String savedPassword;

    public String getSavedPassword() {
        return savedPassword;
    }

    public void setSavedPassword(String password) {
        this.savedPassword = password;
    }
}
