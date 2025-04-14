package pagesobjects;

import org.openqa.selenium.By;

public class PageObjectForMP {
    public static By btn_MarketplaceLogin          = By.cssSelector("button[class='dropdown-toggle btn login-btn']");
    public static By txt_MarketplaceLoginEmail     = By.cssSelector("input[name='email'][type='text']");
    public static By txt_MarketplacePassword       = By.cssSelector("input[name='password']");
    public static By txt_MarketplaceLoginButton    = By.cssSelector("button[class='btn login-btn btn-block']");
    public static By lbl_MarketplaceProfile        = By.cssSelector("[id='dropdownBasic2'] [class='user-details']");
    public static By btn_MarketplaceLogout         = By.xpath("//a[@class='dropdown-item'] //label[text()='Logout']");

}
