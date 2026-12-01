package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** Confirmation pages shown after creating or deleting an account. */
public class AccountPage extends BasePage {

    private final By accountCreatedHeading = By.xpath("//h2[@data-qa='account-created']");
    private final By accountDeletedHeading = By.xpath("//h2[@data-qa='account-deleted']");
    private final By continueButton = By.xpath("//a[@data-qa='continue-button']");

    public AccountPage(WebDriver driver) {
        super(driver);
    }

    public boolean isAccountCreated() {
        return isDisplayed(accountCreatedHeading);
    }

    public boolean isAccountDeleted() {
        return isDisplayed(accountDeletedHeading);
    }

    public void clickContinue() {
        click(continueButton);
    }
}
