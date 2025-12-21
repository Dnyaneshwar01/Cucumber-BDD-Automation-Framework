package testRunner;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import net.masterthought.cucumber.Configuration;
import net.masterthought.cucumber.ReportBuilder;
import org.junit.AfterClass;
import org.junit.runner.RunWith;

import java.io.File;
import java.util.Collections;
import java.util.List;

import static utility.ConfigReader.getProperty;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "@target/failedrun.txt",
        glue = {"stepDefination","utility"},
        plugin = {"json:target/cucumber-report/cucumber.json",
                "rerun:target/failedrun.txt"},
        monochrome = true)

public class FailedRerun {
    @AfterClass
    public static void generateReport(){

        File reportOutputDirectory = new File("target/masterthought-report");

        List<String> jsonFiles = Collections.singletonList("target/cucumber-report/cucumber.json");
        Configuration config= new Configuration(reportOutputDirectory,"BDD Automation Framework");

        config.addClassifications("Platform", getProperty("platform"));
        config.addClassifications("Browser", getProperty("browser"));
        config.addClassifications("Environment",getProperty("application.environment"));

        ReportBuilder reportBuilder = new ReportBuilder(jsonFiles,config);
        reportBuilder.generateReports();
    }

}
