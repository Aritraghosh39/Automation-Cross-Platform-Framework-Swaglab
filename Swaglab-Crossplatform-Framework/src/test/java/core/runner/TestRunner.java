// src/test/java/core/runner/TestRunner.java

package core.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

@CucumberOptions(
    features = "src/test/resources/features/ui/", // Points to the single feature file location
    glue = {"stepDefs", "core.hooks"}, // Points to step definitions and hooks
    plugin = {
        "pretty",
        "html:target/cucumber-reports/cucumber.html",
        "json:target/cucumber-reports/cucumber.json",
        // ExtentReports Adapter Integration
        "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:" 
    },
    // Allows you to run tags like @smoke, @regression
    tags = "@LogIn" 
)
public class TestRunner extends AbstractTestNGCucumberTests {

    // Overrides the data providers to allow parallel execution via TestNG
    @Override
    @DataProvider(parallel = true)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}