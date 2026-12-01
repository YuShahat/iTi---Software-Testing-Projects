package tests;

import base.BaseTest;
import models.UserAccount;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AccountPage;
import pages.RegisterPage;

public class RegisterTest extends BaseTest {

    @Test(description = "TC-001: register a new user with valid data, then delete the account")
    public void testUserRegistration() {
        UserAccount user = UserAccount.random();
        RegisterPage registerPage = new RegisterPage(driver);
        AccountPage accountPage = new AccountPage(driver);

        registerPage.register(user);

        Assert.assertTrue(accountPage.isAccountCreated(), "ACCOUNT CREATED! should be displayed");

        accountPage.clickContinue();
        Assert.assertTrue(accountPage.isLoggedIn(), "The new user should be logged in after registration");

        // Clean up so the test leaves no account behind on the site
        accountPage.clickDeleteAccount();
        Assert.assertTrue(accountPage.isAccountDeleted(), "ACCOUNT DELETED! should be displayed");
    }
}
