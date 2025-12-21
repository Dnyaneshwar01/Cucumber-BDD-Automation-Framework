package utility;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class DriverFactory {

    static Logger logger = LoggerUtility.getLogger(DriverFactory.class);
    private static ThreadLocal<WebDriver> tlDriver = new ThreadLocal<>();

    public static WebDriver init_driver(String browser, Boolean headless) {

        logger.info("Browser value is: " + browser);

        if(browser.equalsIgnoreCase("chrome")) {
            if(headless){
                ChromeOptions options = new ChromeOptions();
                options.addArguments("--headless");
                tlDriver.set(new ChromeDriver(options));
            }
            else {
                tlDriver.set(new ChromeDriver());
            }
        } else if (browser.equalsIgnoreCase("Firefox")) {
            tlDriver.set(new FirefoxDriver());
        }else if(browser.equalsIgnoreCase("Edge")){
            tlDriver.set(new EdgeDriver());
        }

        getDriver().manage().deleteAllCookies();
        getDriver().manage().window().maximize();

        return getDriver();
    }

    public static synchronized WebDriver getDriver(){
        return tlDriver.get();
    }
}
