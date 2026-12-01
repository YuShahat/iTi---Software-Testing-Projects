package base;

import drivers.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import pages.LoginPage;
import utils.ConfigReader;

public abstract class BaseTest {

    protected WebDriver driver;

    @BeforeMethod
    public void setUp() {
        driver = DriverFactory.getDriver();
        driver.manage().window().maximize();
        driver.get(ConfigReader.get("url"));
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        DriverFactory.quitDriver();
    }

    /** Logs in with the account from the configuration and checks that it worked. */
    protected LoginPage loginAsDefaultUser() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(ConfigReader.get("email"), ConfigReader.get("password"));
        Assert.assertTrue(loginPage.isLoggedIn(), "Login failed for the configured test user");
        return loginPage;
    }
}
