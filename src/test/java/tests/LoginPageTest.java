package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginPageTest extends TestBase {

    /*****Techical Section*****/

    private LoginPage loginPage;

    @BeforeMethod
    public void setUp() {
        super.setUp();
        //Initialize LoginPage Class//
        loginPage = new LoginPage(driver);
    }

    /*****Test Section*****/

    @Test
    public void logIntoAccountVerification() throws InterruptedException {
        loginPage.clickMyAccountButton();
        loginPage.enterUsernameOrEmail();
        loginPage.enterPassword();
        loginPage.clickLoginButton();

        Assert.assertTrue(loginPage.logoutButtonDisplayedCheck(), "Account is not logged in correctly. Log out text is not displayed");
    }

}
