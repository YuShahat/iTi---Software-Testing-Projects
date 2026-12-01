package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    private final By signupLoginLink = By.xpath("//a[@href='/login']");
    private final By emailField = By.xpath("//input[@data-qa='login-email']");
    private final By passwordField = By.xpath("//input[@data-qa='login-password']");
    private final By loginButton = By.xpath("//button[@data-qa='login-button']");
    private final By loginHeading = By.xpath("//h2[normalize-space()='Login to your account']");
    private final By loginError = By.xpath("//p[contains(text(),'Your email or password is incorrect!')]");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void openLoginPage() {
        click(signupLoginLink);
    }

    public void login(String email, String password) {
        openLoginPage();
        type(emailField, email);
        type(passwordField, password);
        click(loginButton);
    }

    public boolean isLoginFormDisplayed() {
        return isDisplayed(loginHeading);
    }

    public boolean isLoginErrorDisplayed() {
        return isDisplayed(loginError);
    }
}
