package stepDefination;

import TestScripts.marketPlaceTestScripts;
import cucumber.api.java.en.*;

import static TestScripts.marketPlaceTestScripts.loginInMarketplace;
import static TestScripts.marketPlaceTestScripts.logoutFormMarketplace;

public class stepDefination {

    @Given("Setup the browser")
    public void setup_the_browser() {
        System.out.println("Browser Launch");

    }
    @Given("User logged in to marketplace with {string} user")
    public void user_logged_in_to_marketplace_with_user(String user)throws InterruptedException {
        loginInMarketplace(user);
    }

    @Then("User search the company and validate it")
    public void user_search_the_company_and_validate_it() {

    }
    @Then("Logout form marketplace")
    public void logout_form_marketplace() throws InterruptedException {
        logoutFormMarketplace();
    }

}
