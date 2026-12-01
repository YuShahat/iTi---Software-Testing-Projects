package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import utils.ConfigReader;

public class LoginTest extends BaseTest {

    @Test(description = "TC-005 / TC-009: login with valid credentials")
    public void testSuccessfulLogin() {
        LoginPage loginPage = loginAsDefaultUser();

        Assert.assertTrue(loginPage.isLoggedIn(), "The 'Logged in as' label should be displayed");
    }

    @Test(description = "TC-006: login with a wrong password shows an error")
    public void testLoginWithInvalidPassword() {
        LoginPage loginPage = new LoginPage(driver);

        loginPage.login(ConfigReader.get("email"), "WrongPassword!999");

        Assert.assertTrue(loginPage.isLoginErrorDisplayed(),
                "An error message should be shown for a wrong password");
    }

    @Test(description = "TC-004: logout returns the user to the login page")
    public void testLogout() {
        LoginPage loginPage = loginAsDefaultUser();

        loginPage.logout();

        Assert.assertTrue(loginPage.isLoginFormDisplayed(), "The login form should be displayed after logout");
    }
}
