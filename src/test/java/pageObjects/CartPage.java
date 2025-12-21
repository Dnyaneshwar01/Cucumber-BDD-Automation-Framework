package pageObjects;

import org.openqa.selenium.By;
import utility.TestBaseLibrary;

public class CartPage extends TestBaseLibrary {

    private final By cartIcon             = By.cssSelector("a[id='nav-cart']");
    private final By deleteButton         = By.xpath("//input[@value='Delete']");
    private final By quantityDropdown     = By.name("quantity");
    private final By proceedToCheckoutBtn = By.name("proceedToRetailCheckout");

    public void openCart() {
        click(cartIcon);
    }

    public void removeItem() {
        if(isElementDisplayed(deleteButton)){
            click(deleteButton);
        }
    }

    public void updateQuantityToOne() {
        getDriver().findElement(quantityDropdown).sendKeys("1");
    }

    public void proceedToCheckout() {
        click(proceedToCheckoutBtn);
    }
}
