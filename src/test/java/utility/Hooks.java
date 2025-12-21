package utility;


import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;


public class Hooks {
    Logger logger = LoggerUtility.getLogger(this.getClass());

    WebDriver driver;

    @Before
    public void setUp() {
        String browser = ConfigReader.getProperty("browser");
        boolean isheadless = Boolean.parseBoolean(ConfigReader.getProperty("headless"));
        DriverFactory.init_driver(browser, isheadless);
        logger.info("Driver initialized");
    }

    @After
    public void tearDown(Scenario scenario) {
        driver = DriverFactory.getDriver();

        if(driver != null && scenario.isFailed()) {
            byte[] screenshot = ((TakesScreenshot)driver).getScreenshotAs(OutputType.BYTES);
            scenario.attach(screenshot, "image/png", scenario.getName());
        }

        if (driver != null){
            driver.quit();
        }
    }
}
