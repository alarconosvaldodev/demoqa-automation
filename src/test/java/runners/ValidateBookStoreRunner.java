package runners;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/features/ValidateBookStore.feature",
        glue = {"stepDefinitions"},
        plugin = {"pretty", "html:target/cucumber-report1.html"},
        monochrome = true
)
public class ValidateBookStoreRunner {
}

