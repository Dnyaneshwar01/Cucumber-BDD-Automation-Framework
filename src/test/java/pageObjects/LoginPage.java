package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utility.TestBaseLibrary;

public class LoginPage extends TestBaseLibrary {

//    private WebDriver driver;
//    public LoginPage(WebDriver driver) {
//        this.driver = driver;
//    }

    private final By emailField = By.id("ap_email");
    private final By continueButton = By.id("continue");
    private final By passwordField = By.id("ap_password");
    private final By signInButton = By.id("signInSubmit");


    public void login(String username, String password) {

}

}
