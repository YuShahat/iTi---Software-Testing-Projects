package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductsPage extends BasePage {

    private final By productsTitle = By.xpath("//h2[contains(text(),'All Products')]");
    private final By firstProductName = By.xpath("(//div[contains(@class,'productinfo')]/p)[1]");
    private final By firstProductAddToCart = By.xpath("(//a[contains(@class,'add-to-cart')])[1]");
    private final By addedModalTitle = By.xpath("//h4[contains(text(),'Added!')]");
    private final By continueShoppingButton = By.xpath("//button[contains(text(),'Continue Shopping')]");

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    public String getPageTitleText() {
        return getText(productsTitle);
    }

    /** Adds the first product of the list to the cart and returns its name. */
    public String addFirstProductToCart() {
        String productName = getText(firstProductName);
        click(firstProductAddToCart);
        return productName;
    }

    public boolean isAddedConfirmationDisplayed() {
        return isDisplayed(addedModalTitle);
    }

    public void clickContinueShopping() {
        click(continueShoppingButton);
    }
}
