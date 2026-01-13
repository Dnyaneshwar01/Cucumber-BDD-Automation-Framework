package testRunner;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import net.masterthought.cucumber.Configuration;
import net.masterthought.cucumber.ReportBuilder;
import org.junit.AfterClass;
import org.junit.runner.RunWith;

import java.io.File;
import java.util.List;

import static utility.ConfigReader.getProperty;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "@target/failedrerun.txt",
        glue = {"stepDefination","utility"},
        plugin = {"json:target/cucumber-report/cucumber.json"},
        monochrome = true)

public class FailedTestRunner {
    @AfterClass
    public static void generateReport(){

        File reportOutputDirectory = new File("target/masterthought-report");

        List<String> jsonFiles = List.of("target/cucumber-report/cucumber.json");
        Configuration config= new Configuration(reportOutputDirectory,"BDD Automation Framework");

        config.addClassifications("Platform", getProperty("platform"));
        config.addClassifications("Browser", getProperty("browser"));
        config.addClassifications("Environment",getProperty("application.environment"));

        ReportBuilder reportBuilder = new ReportBuilder(jsonFiles,config);
        reportBuilder.generateReports();
    }

}
