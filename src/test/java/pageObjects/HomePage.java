package pageObjects;

import org.openqa.selenium.By;
import utility.TestBaseLibrary;

public class HomePage extends TestBaseLibrary {


    private By signInLink          = By.id("nav-link-accountList");
    private By loggedInUser        = By.id("nav-link-accountList-nav-line-1");
    private By searchBox           = By.cssSelector("input[id='twotabsearchtextbox']");
    private By searchButton        = By.cssSelector("input[id='nav-search-submit-button']");
    private By electronicsMenu     = By.xpath("//span[text()='Electronics']");
    private By headphonesOption    = By.xpath("//span[text()='Headphones']");
    private By btn_continueShoping = By.cssSelector("button[alt='Continue shopping']");

    public void clickSignIn() {
        waitForClickable(signInLink);
        click(signInLink);
    }

    public boolean isUserLoggedIn() {
        if(isElementDisplayed(btn_continueShoping)){
            click(btn_continueShoping);
        }
        waitForVisible(loggedInUser);
        return isElementDisplayed(loggedInUser);
    }

    public void searchProduct(String product) {
        enterText(searchBox, product);
        click(searchButton);
    }

    public void navigateToHeadphones() {
        mouseHover(electronicsMenu);
        click(headphonesOption);
    }
}
