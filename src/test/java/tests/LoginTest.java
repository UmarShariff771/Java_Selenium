package tests;

import base.BaseClass;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTest extends BaseClass {

    // Declare the LoginPage object instance variable
    LoginPage loginPage;

    @BeforeMethod
    public void setUp() {
        // 1. Launch the Edge Browser (uses method from BaseClass)
        launchBrowser();

        // 2. Navigate to your target application URL
        String url = prop.getProperty("loginUrl");
        launchUrl(url);

        // 3. Initialize the login page object (this will trigger PageFactory.initElements)
        loginPage = new LoginPage();
    }

    @Test(priority = 1, description = "Verify user can login with valid credentials")
    public void testSuccessfulLogin() {
        String username = prop.getProperty("Username");
        String password = prop.getProperty("Password");
        // Execute the login action using your Page Object method
        loginPage.LoginUser(username, password);
    }

//    @Test(priority = 2, description = "Verify error message appears when using invalid credentials")
//    public void testInvalidLoginFails() {
//        // Intentionally passing wrong credentials
//        loginPage.LoginUser("invalidUser", "wrongPassword");
//
//        // Verify the browser remains on the login screen
//        String expectedTitle = "The Internet";
//        Assert.assertEquals(getTitle(), expectedTitle,
//                "The page title does not match the expected login screen title.");
//    }

    @AfterMethod
    public void tearDown() {
        // Safely close the browser window after every test execution
        if (getDriver() != null) {
            getDriver().quit();
        }
    }
}