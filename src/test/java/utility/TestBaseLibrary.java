package utility;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.*;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.*;

import static utility.DriverFactory.getDriver;

public class TestBaseLibrary {


    private static final Logger logger = LoggerUtility.getLogger(TestBaseLibrary.class);
    private static final int DEFAULT_WAIT = Integer.parseInt(ConfigReader.getProperty("wait.timeout"));

    public WebDriver getDriver() {
        return DriverFactory.getDriver();
    }

    private WebDriverWait getWait(int seconds) {
        return new WebDriverWait(getDriver(), Duration.ofSeconds(seconds));
    }

    public WebElement waitForVisible(By locator) {
        return waitForVisible(locator, DEFAULT_WAIT);
    }

    public WebElement waitForVisible(By locator, int timeout) {
        logger.info("Waiting for visibility of: ", locator);
        return getWait(timeout).until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public WebElement waitForClickable(By locator) {
        logger.info("Waiting for element to be clickable: ", locator);
        return getWait(DEFAULT_WAIT).until(ExpectedConditions.elementToBeClickable(locator));
    }

    public void click(By locator) {
        try {
            waitForClickable(locator).click();
        } catch (StaleElementReferenceException e) {
            logger.warn("Stale element detected. Retrying click: ", locator);
            waitForClickable(locator).click();
        } catch (Exception e) {
            logger.error("Normal click failed. Trying JS click:", locator, e);
            jsClick(locator);
        }
    }

    private void jsClick(By locator) {
        WebElement element = getDriver().findElement(locator);
        ((JavascriptExecutor) getDriver()).executeScript("arguments[0].click();", element);
    }

    public void enterText(By locator, String text) {
        WebElement element = waitForVisible(locator);
        element.clear();
        element.sendKeys(text);
        logger.info("Entered text into ", locator);
    }

    public void enterKey(By locator, Keys key) {
        waitForVisible(locator).sendKeys(key);
    }

    public String getText(By locator) {
        try {
            String text = waitForVisible(locator).getText().trim();
            return text;
        } catch (Exception e) {
            logger.error("Failed to fetch text from ", locator, e);
            return "";
        }
    }

    public List<String> getAllTexts(By locator) {
        List<String> texts = new ArrayList<>();
        List<WebElement> elements = getDriver().findElements(locator);

        for (WebElement element : elements) {
            texts.add(element.getText().trim());
        }
        return texts;
    }

    public void selectByVisibleText(By locator, String value) {
        WebElement element = waitForVisible(locator);
        new Select(element).selectByVisibleText(value);
    }

    public void mouseHover(By locator) {
        WebElement element = waitForVisible(locator);
        new Actions(getDriver()).moveToElement(element).perform();
    }

    public void mouseHoverAndClick(By locator) {
        WebElement element = waitForClickable(locator);
        new Actions(getDriver()).moveToElement(element).click().perform();
    }

    public String takeScreenshot(String name) {

        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String path = "target/screenshots/" + name + "_" + timestamp + ".png";

        try {
            File src = ((TakesScreenshot) getDriver()).getScreenshotAs(OutputType.FILE);
            FileHandler.copy(src, new File(path));
            logger.info("Screenshot saved at ", path);
        } catch (IOException e) {
            logger.error("Failed to capture screenshot", e);
        }
        return path;
    }

    public boolean isElementDisplayed(By locator) {
        try {
            return !getDriver().findElements(locator).isEmpty() && getDriver().findElement(locator).isDisplayed();
        } catch (Exception e) {
            logger.warn("Element not displayed: {}", locator);
            return false;
        }
    }

    public void setImplicitWait(int seconds) {
        getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(seconds));
    }
}
