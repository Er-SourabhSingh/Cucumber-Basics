package testRunner;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/Features",
        glue = "stepDefinitions",
        dryRun = false, // its ensure all methods are implement or not (cross-check) corresponding to feature
        monochrome = true,
        plugin = {"pretty","html:./test-output//test-output.html"},
        tags = "@sanity or @regression"
)
public class TestRunner {
}
