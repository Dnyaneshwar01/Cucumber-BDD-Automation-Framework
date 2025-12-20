package pageObjects;

import org.openqa.selenium.By;
import utility.TestBaseLibrary;

public class ProductDetailPage extends TestBaseLibrary {

    private final By addToCartButton = By.id("add-to-cart-button");

    public void addToCart() {
        click(addToCartButton);
    }
}
