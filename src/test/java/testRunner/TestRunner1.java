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

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/java/features",
        glue = {"stepDefination","utility"},
        plugin = {"json:target/cucumber-report/cucumber.json"},
        tags = "@P1Test",
        dryRun = false,
        publish = false,
        monochrome = true)

public class TestRunner1 {

    @AfterClass
    public static void generateReport(){

        File reportOutputDirectory = new File("target/masterthought-report");

        List<String> jsonFiles = Collections.singletonList("target/cucumber-report/cucumber.json");
        Configuration config= new Configuration(reportOutputDirectory,"BDD Automation Framework");

        config.addClassifications("Platform", "Windows");
        config.addClassifications("Browser", "Chrome");
        config.addClassifications("Environment","QA");

        ReportBuilder reportBuilder = new ReportBuilder(jsonFiles,config);
        reportBuilder.generateReports();
    }
}
