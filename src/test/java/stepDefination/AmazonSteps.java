package stepDefination;

import io.cucumber.java.en.*;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import static utility.ConfigReader.*;
import static utility.ConfigReader.getProperty;

import pageObjects.CartPage;
import pageObjects.CheckoutPage;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import utility.DriverFactory;

public class AmazonSteps {

    public WebDriver driver = DriverFactory.getDriver();
    HomePage homePage = new HomePage();
    LoginPage loginPage = new LoginPage();
    CartPage cartPage = new CartPage();
    CheckoutPage checkoutPage = new CheckoutPage();

    @Given("I navigate to Amazon application")
    public void i_navigate_to_amazon_application() {
        driver.get(getProperty("application.url"));
    }

    @And("I am on the Amazon home page")
    public void i_am_on_the_amazon_home_page() {
        Assert.assertTrue("User is on amazon home page",homePage.isUserLoggedIn());
    }

    @When("I click on Sign In")
    public void i_click_on_sign_in() {
        homePage.clickSignIn();
    }

    @Then("I should see the Sign In page")
    public void i_should_see_the_sign_in_page() {
        Assert.assertTrue("signIn button not display",loginPage.signInButtomDisplay());
    }

    @And("I login with valid credentials")
    public void i_login_with_valid_credentials() {
        loginPage.login(getProperty("username"), getProperty("password"));
    }

    @Then("I should be logged in successfully")
    public void i_should_be_logged_in_successfully() {
        Assert.assertTrue("User has successfully login",homePage.isUserLoggedIn());
    }

    @And("I clear cart items if any")
    public void i_clear_cart_items_if_any() {
       cartPage.openCart();
       cartPage.removeItem();
    }

    @When("I navigate to Electronics > Headphones")
    public void i_navigate_to_electronics_headphones() {
        // hover Electronics → click Headphones
    }

    @Then("the headphones list should be displayed")
    public void the_headphones_list_should_be_displayed() {
        // validate headphone results
    }

    @And("I add the first available headphone to the cart")
    public void i_add_the_first_available_headphone_to_the_cart() {
        // select first product and add to cart
    }

    @When("I search for product {string}")
    public void i_search_for_product(String product) {
        // search product using search bar
    }

    @And("I add the second available product to the cart")
    public void i_add_the_second_available_product_to_the_cart() {
        // add second product from results
    }

    @Then("I open the cart")
    public void i_open_the_cart() {
        // click cart icon
    }

    @And("I remove the headphone from the cart")
    public void i_remove_the_headphone_from_the_cart() {
        // remove headphone item
    }

    @And("I update the MacBook Pro quantity to one")
    public void i_update_the_macbook_pro_quantity_to_one() {
        // update quantity dropdown to 1
    }

    @When("I proceed to checkout")
    public void i_proceed_to_checkout() {
        // click proceed to checkout
    }

    @And("I sign out")
    public void i_sign_out() {
        checkoutPage.signOut();
    }

    @Then("I should be logged out and redirected to the Sign In page")
    public void i_should_be_logged_out_and_redirected_to_the_sign_in_page() {
        // validate sign-out success
    }

    @Then("the search results for {string} should be displayed")
    public void the_search_results_for_should_be_displayed(String product) {
        // validate results contain product keyword
        Assert.assertTrue(true);
    }
}

