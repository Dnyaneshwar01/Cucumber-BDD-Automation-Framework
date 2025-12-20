package pageObjects;

import org.openqa.selenium.By;
import utility.TestBaseLibrary;

import java.util.List;

public class SearchResultsPage extends TestBaseLibrary {

    private final By productResults = By.xpath("//div[@data-component-type='s-search-result']");

    public boolean isResultDisplayed() {
        List<?> products = getDriver().findElements(productResults);
        return products.size() > 0;
    }

    public void openFirstProduct() {

        getDriver().findElements(productResults).get(0).click();
    }

    public void openSecondProduct() {
        getDriver().findElements(productResults).get(1).click();
    }
}
