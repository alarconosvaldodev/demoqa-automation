package runners;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/features/ValidateForm.feature",
        glue = {"stepDefinitions"},
        plugin = {"pretty", "html:target/cucumber-report2.html"},
        monochrome = true
)
public class ValidateFormRunner {
}

