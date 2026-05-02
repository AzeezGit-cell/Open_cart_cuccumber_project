package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

@CucumberOptions(
        features  = "src/test/resources/features",
        glue      = { "step_definitions", "hooks" },
        tags      = "@regression or @smoke or @datadriven",   // run all by default
        plugin    = {
                "pretty",
                "html:reports/cucumber-html-report.html",
                "json:reports/cucumber-json-report.json",
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
        },
        monochrome = true
)
public class TestRunner extends AbstractTestNGCucumberTests {

    /**
     * Returning parallel = true here enables parallel scenario execution
     * controlled by TestNG thread-count in testng.xml.
     */
    @Override
    @DataProvider(parallel = false)   // set to true + thread-count in testng.xml for parallel
    public Object[][] scenarios() {
        return super.scenarios();
    }
}
