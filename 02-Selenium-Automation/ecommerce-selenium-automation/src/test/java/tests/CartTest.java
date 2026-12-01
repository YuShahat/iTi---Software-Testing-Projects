package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.ProductsPage;

public class CartTest extends BaseTest {

    @Test(description = "TC-016 / TC-017: the added product is listed in the cart")
    public void testProductInCart() {
        loginAsDefaultUser();
        ProductsPage productsPage = new ProductsPage(driver);
        CartPage cartPage = new CartPage(driver);

        productsPage.openProducts();
        String productName = productsPage.addFirstProductToCart();
        productsPage.clickContinueShopping();
        productsPage.openCart();

        Assert.assertTrue(cartPage.isCartPageDisplayed(), "Cart page was not opened");
        Assert.assertTrue(cartPage.isProductInCart(productName),
                "Product '" + productName + "' was not found in the cart");
    }
}
