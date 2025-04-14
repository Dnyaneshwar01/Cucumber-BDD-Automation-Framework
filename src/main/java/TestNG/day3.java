package TestNG;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class day3 {

    @BeforeTest
    public void webAutomationLogin() {
        System.out.println("Before Test ::  Web Automation Login");
    }

    @Test
    public void MobileAutomationLogin() {
        System.out.println("Mobile Automation Login");
    }

    @Test
    public void ApiAutomation() {
        System.out.println("API Automation");
    }

}
