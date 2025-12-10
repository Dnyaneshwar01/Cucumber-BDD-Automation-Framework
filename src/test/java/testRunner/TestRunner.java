package testRunner;

import cucumber.api.CucumberOptions;
import cucumber.api.junit.Cucumber;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions
        (features = "src/test/java/features",
        glue = "stepDefination",
        plugin = {"pretty","html:target/cucumber-html-report","json:cucumber.json"},
        tags = "@Test"
)

        public class TestRunner {

}
