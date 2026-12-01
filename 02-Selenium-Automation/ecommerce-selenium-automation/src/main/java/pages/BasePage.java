package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import utils.ConfigReader;
import utils.WaitUtils;

/**
 * Common actions shared by all page objects, plus the header links that
 * appear on every page of the site.
 */
public abstract class BasePage {

    protected final WebDriver driver;
    protected final int timeout;

    private static final By LOGGED_IN_USER = By.xpath("//a[contains(text(),'Logged in as')]");
    private static final By LOGOUT_LINK = By.xpath("//a[@href='/logout']");
    private static final By DELETE_ACCOUNT_LINK = By.xpath("//a[@href='/delete_account']");
    private static final By PRODUCTS_LINK = By.xpath("//a[@href='/products']");
    private static final By CART_LINK = By.xpath("//a[contains(@href,'/view_cart')]");

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.timeout = ConfigReader.getInt("timeout", 10);
    }

    // ---------- generic actions ----------

    protected WebElement waitVisible(By locator) {
        return WaitUtils.waitForElementToBeVisible(driver, locator, timeout);
    }

    /**
     * Clicks an element. The site shows ad iframes that sometimes cover buttons
     * and cause ElementClickInterceptedException, so in that case the element is
     * scrolled into view and clicked with JavaScript.
     */
    protected void click(By locator) {
        WebElement element = WaitUtils.waitForElementToBeClickable(driver, locator, timeout);
        try {
            element.click();
        } catch (ElementClickInterceptedException e) {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
            js.executeScript("arguments[0].click();", element);
        }
    }

    protected void type(By locator, String text) {
        WebElement element = waitVisible(locator);
        element.clear();
        element.sendKeys(text);
    }

    protected void selectByVisibleText(By locator, String text) {
        new Select(waitVisible(locator)).selectByVisibleText(text);
    }

    protected String getText(By locator) {
        return waitVisible(locator).getText().trim();
    }

    protected boolean isDisplayed(By locator) {
        return isDisplayed(locator, timeout);
    }

    protected boolean isDisplayed(By locator, int seconds) {
        try {
            return WaitUtils.waitForElementToBeVisible(driver, locator, seconds).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }

    // ---------- header (available on every page) ----------

    public boolean isLoggedIn() {
        return isDisplayed(LOGGED_IN_USER);
    }

    public void logout() {
        click(LOGOUT_LINK);
    }

    public void clickDeleteAccount() {
        click(DELETE_ACCOUNT_LINK);
    }

    public void openProducts() {
        click(PRODUCTS_LINK);
    }

    public void openCart() {
        click(CART_LINK);
    }
}
