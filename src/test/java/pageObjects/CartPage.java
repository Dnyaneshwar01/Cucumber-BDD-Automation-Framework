package pageObjects;

import org.openqa.selenium.By;
import utility.TestBaseLibrary;

public class CartPage extends TestBaseLibrary {

    private By cartIcon = By.id("nav-cart");
    private By deleteButton = By.xpath("//input[@value='Delete']");
    private By quantityDropdown = By.name("quantity");
    private By proceedToCheckoutBtn = By.name("proceedToRetailCheckout");

    public void openCart() {
        click(cartIcon);
    }

    public void removeItem() {
        click(deleteButton);
    }

    public void updateQuantityToOne() {
        getDriver().findElement(quantityDropdown).sendKeys("1");
    }

    public void proceedToCheckout() {
        click(proceedToCheckoutBtn);
    }
}
