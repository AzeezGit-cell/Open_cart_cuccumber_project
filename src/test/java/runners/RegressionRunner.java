package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

/**
 * Run only scenarios tagged @regression.
 * Equivalent to the regression.xml TestNG suite from the original project.
 */
@CucumberOptions(
        features  = "src/test/resources/features",
        glue      = { "step_definitions", "hooks" },
        tags      = "@regression",
        plugin    = {
                "pretty",
                "html:reports/regression-report.html",
                "json:reports/regression-report.json",
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
        },
        monochrome = true
)
public class RegressionRunner extends AbstractTestNGCucumberTests {
}
