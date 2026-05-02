package hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import test_base.ScenarioContext;

public class Hooks {

    private final ScenarioContext context;

    // PicoContainer injects ScenarioContext automatically
    public Hooks(ScenarioContext context) {
        this.context = context;
    }

    @Before
    public void setUp(Scenario scenario) throws Exception {
        // Load config.properties
        context.loadConfig();

        // Read browser / OS from config (can be overridden via system properties)
        String browser = System.getProperty("browser",
                context.p.getProperty("browser", "chrome"));
        String os      = System.getProperty("os",
                context.p.getProperty("os", "windows"));

        context.initDriver(browser, os);

        context.logger.info("=== Scenario started: " + scenario.getName() + " ===");
    }

    @After
    public void tearDown(Scenario scenario) {
        // Attach screenshot on failure
        if (scenario.isFailed() && context.getDriver() != null) {
            try {
                byte[] screenshot = ((TakesScreenshot) context.getDriver())
                        .getScreenshotAs(OutputType.BYTES);
                scenario.attach(screenshot, "image/png", scenario.getName());
                context.logger.error("Scenario FAILED — screenshot attached: " + scenario.getName());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        context.logger.info("=== Scenario finished: " + scenario.getName()
                + " | Status: " + scenario.getStatus() + " ===");

        context.quitDriver();
    }
}
