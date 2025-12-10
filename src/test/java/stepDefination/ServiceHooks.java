package stepDefination;


import cucumber.api.java.After;
import cucumber.api.java.Before;
import org.apache.log4j.Hierarchy;
import org.apache.log4j.Logger;
import utility.TestBase;

public class ServiceHooks {
    TestBase testBase;
    private Hierarchy LoggerHelper;
    Logger log = LoggerHelper.getLogger(String.valueOf(ServiceHooks.class));

    @Before
    public void initializeTest() {
        System.out.println("-------------HOOKS-Before------------------");
        testBase = new TestBase();
        testBase.setupBrowser(testBase.getProperty("url"), testBase.getProperty("browser"));
    }

    @After
    public void endTest(){
        System.out.println("-------------HOOKS-After------------------");
        TestBase.driver.quit();
    }
}
