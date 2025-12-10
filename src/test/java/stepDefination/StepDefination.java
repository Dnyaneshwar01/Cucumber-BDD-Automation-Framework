package stepDefination;

import cucumber.api.java.en.*;
import io.cucumber.datatable.*;

import static testScripts.MarketPlaceTestScripts.loginInMarketplace;
import static testScripts.MarketPlaceTestScripts.logoutFormMarketplace;

public class StepDefination {

    @Given("Setup the browser")
    public void setup_the_browser() {
        System.out.println("Browser Launch");

    }
    @Given("User logged in to marketplace with {string} user")
    public void user_logged_in_to_marketplace_with_user(String user) {
        loginInMarketplace(user);
    }

    @Then("User search the company and validate it")
    public void user_search_the_company_and_validate_it() {

    }
    @Then("Logout form marketplace")
    public void logout_form_marketplace() {
        logoutFormMarketplace();
    }

    @Given("User search the company and validate following orgs")
    public void user_different_company(DataTable datatable) {
//        System.out.println(map.get("Vendor"));
//        System.out.println(map.get("Buyer"));
    }

}
