package utility;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class TestBase {

    public static WebDriver driver;
    public ChromeOptions options;
    public static Properties prop;

    public WebDriver setupBrowser(String url, String browser) {
        System.out.println("===========================Luanching Browser===================");
        options = new ChromeOptions();
        options.addArguments("--ignore-certificate-errors");
        options.addArguments("--disable-popup-blocking");
        options.addArguments("--incognito");
        if(browser.equalsIgnoreCase("Chrome")) {
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
        }
        driver.manage().window().maximize();
        driver.get(url);
        return driver;
    }
public static String getProperty(String key) {
    try {
        prop = new Properties();
        FileInputStream fs = new FileInputStream(System.getProperty("user.dir")+"//config.properties");
        prop.load(fs);
    } catch (IOException e) {
        e.printStackTrace();
    }
    return prop.getProperty(key);
}

}
