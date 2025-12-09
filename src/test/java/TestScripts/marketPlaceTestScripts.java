package TestScripts;

import org.junit.rules.Timeout;
import pagesobjects.PageObjectForMP;
import utility.Common;
import utility.TestBase;

public class marketPlaceTestScripts extends TestBase{

 static Common common = new Common();

 public static void loginInMarketplace(String user)  {
  Timeout.seconds(10);
  driver.findElement(PageObjectForMP.btn_MarketplaceLogin).click();
  driver.findElement(PageObjectForMP.txt_MarketplaceLoginEmail).sendKeys(getProperty("username"));
  driver.findElement(PageObjectForMP.txt_MarketplacePassword).sendKeys(getProperty("password"));
  driver.findElement(PageObjectForMP.txt_MarketplaceLoginButton).click();
 }
 public static void logoutFormMarketplace() {
  common.waitUntilElementLocated(PageObjectForMP.lbl_MarketplaceProfile);
  driver.findElement(PageObjectForMP.lbl_MarketplaceProfile).click();
  driver.findElement(PageObjectForMP.btn_MarketplaceLogout).click();
 }

}
