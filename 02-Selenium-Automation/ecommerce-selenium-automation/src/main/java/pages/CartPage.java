package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage extends BasePage {

    private final By cartPageTitle =
            By.xpath("//li[contains(@class,'active') and contains(text(),'Shopping Cart')]");
    private final By proceedToCheckoutButton = By.xpath("//a[contains(text(),'Proceed To Checkout')]");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public boolean isCartPageDisplayed() {
        return isDisplayed(cartPageTitle);
    }

    public boolean isProductInCart(String productName) {
        By productLink = By.xpath("//td[@class='cart_description']//a[normalize-space()=\"" + productName + "\"]");
        return isDisplayed(productLink);
    }

    public void proceedToCheckout() {
        click(proceedToCheckoutButton);
    }
}
