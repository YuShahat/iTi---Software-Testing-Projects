package pages;

import models.UserAccount;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterPage extends BasePage {

    // Step 1 - New User Signup
    private final By signupLoginLink = By.xpath("//a[@href='/login']");
    private final By nameField = By.name("name");
    private final By signupEmailField = By.xpath("//input[@data-qa='signup-email']");
    private final By signupButton = By.xpath("//button[@data-qa='signup-button']");

    // Step 2 - Account Information
    private final By titleMr = By.id("id_gender1");
    private final By passwordField = By.id("password");
    private final By dayDropdown = By.id("days");
    private final By monthDropdown = By.id("months");
    private final By yearDropdown = By.id("years");
    private final By newsletterCheckbox = By.id("newsletter");
    private final By offersCheckbox = By.id("optin");
    private final By firstNameField = By.id("first_name");
    private final By lastNameField = By.id("last_name");
    private final By companyField = By.id("company");
    private final By addressField = By.id("address1");
    private final By address2Field = By.id("address2");
    private final By countryDropdown = By.id("country");
    private final By stateField = By.id("state");
    private final By cityField = By.id("city");
    private final By zipcodeField = By.id("zipcode");
    private final By mobileNumberField = By.id("mobile_number");
    private final By createAccountButton = By.xpath("//button[@data-qa='create-account']");

    public RegisterPage(WebDriver driver) {
        super(driver);
    }

    public void startSignup(String name, String email) {
        click(signupLoginLink);
        type(nameField, name);
        type(signupEmailField, email);
        click(signupButton);
    }

    public void fillAccountInformation(UserAccount user) {
        click(titleMr);
        type(passwordField, user.password());

        selectByVisibleText(dayDropdown, user.birthDay());
        selectByVisibleText(monthDropdown, user.birthMonth());
        selectByVisibleText(yearDropdown, user.birthYear());

        click(newsletterCheckbox);
        click(offersCheckbox);

        type(firstNameField, user.firstName());
        type(lastNameField, user.lastName());
        type(companyField, user.company());
        type(addressField, user.address());
        type(address2Field, user.address2());
        selectByVisibleText(countryDropdown, user.country());
        type(stateField, user.state());
        type(cityField, user.city());
        type(zipcodeField, user.zipcode());
        type(mobileNumberField, user.mobileNumber());
    }

    public void clickCreateAccount() {
        click(createAccountButton);
    }

    /** Runs the whole registration form for the given user. */
    public void register(UserAccount user) {
        startSignup(user.name(), user.email());
        fillAccountInformation(user);
        clickCreateAccount();
    }
}
