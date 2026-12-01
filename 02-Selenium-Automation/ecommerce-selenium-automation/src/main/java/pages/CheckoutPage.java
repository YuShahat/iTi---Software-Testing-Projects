package pages;

import models.PaymentDetails;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage extends BasePage {

    private final By placeOrderButton = By.xpath("//a[contains(text(),'Place Order')]");
    private final By cardNameField = By.xpath("//input[@data-qa='name-on-card']");
    private final By cardNumberField = By.xpath("//input[@data-qa='card-number']");
    private final By cvcField = By.xpath("//input[@data-qa='cvc']");
    private final By expiryMonthField = By.xpath("//input[@data-qa='expiry-month']");
    private final By expiryYearField = By.xpath("//input[@data-qa='expiry-year']");
    private final By payAndConfirmButton = By.xpath("//button[@data-qa='pay-button']");
    private final By orderSuccessMessage =
            By.xpath("//p[contains(text(),'Congratulations! Your order has been confirmed!')]");

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    /** Clicks Place Order, fills the payment form and confirms the payment. */
    public void placeOrder(PaymentDetails payment) {
        click(placeOrderButton);
        type(cardNameField, payment.nameOnCard());
        type(cardNumberField, payment.cardNumber());
        type(cvcField, payment.cvc());
        type(expiryMonthField, payment.expiryMonth());
        type(expiryYearField, payment.expiryYear());
        click(payAndConfirmButton);
    }

    public boolean isOrderPlacedSuccessfully() {
        return isDisplayed(orderSuccessMessage, 15);
    }
}
