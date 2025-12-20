package pageObjects;

import org.openqa.selenium.By;
import utility.TestBaseLibrary;

public class CheckoutPage extends TestBaseLibrary {

    private By accountMenu    = By.id("nav-link-accountList");
    private By signOutButton  = By.xpath("//span[text()='Sign Out']");

    public void signOut() {
       mouseHover(accountMenu);
       click(signOutButton);
    }

}
