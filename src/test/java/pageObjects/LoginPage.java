package pageObjects;

import org.openqa.selenium.By;
import utility.TestBaseLibrary;

public class LoginPage extends TestBaseLibrary {

    private final By txt_email       = By.cssSelector("input[id='ap_email_login']");
    private final By btn_continue    = By.cssSelector("span[id='continue']");
    private final By txt_password    = By.cssSelector("input[id='ap_password']");
    private final By btn_signIn      = By.cssSelector("input[id='signInSubmit']");


    public void login(String username, String password) {
        enterText(txt_email, username);
        click(btn_continue);
        enterText(txt_password, password);
        click(btn_signIn);
    }

    public boolean signInButtomDisplay() {
        return isElementDisplayed(txt_email);
    }

}
