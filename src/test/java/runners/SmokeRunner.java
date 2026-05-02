package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

/**
 * Run only scenarios tagged @smoke.
 */
@CucumberOptions(
        features  = "src/test/resources/features",
        glue      = { "step_definitions", "hooks" },
        tags      = "@smoke",
        plugin    = {
                "pretty",
                "html:reports/smoke-report.html",
                "json:reports/smoke-report.json",
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
        },
        monochrome = true
)
public class SmokeRunner extends AbstractTestNGCucumberTests {
}
