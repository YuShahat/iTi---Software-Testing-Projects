package tests;

import base.BaseTest;
import models.PaymentDetails;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.CheckoutPage;
import pages.ProductsPage;

public class CheckoutTest extends BaseTest {

    @Test(description = "TC-021 / TC-024 / TC-027: complete a purchase from the cart to order confirmation")
    public void testCompleteCheckout() {
        loginAsDefaultUser();
        ProductsPage productsPage = new ProductsPage(driver);
        CartPage cartPage = new CartPage(driver);
        CheckoutPage checkoutPage = new CheckoutPage(driver);

        productsPage.openProducts();
        productsPage.addFirstProductToCart();
        productsPage.clickContinueShopping();
        productsPage.openCart();
        Assert.assertTrue(cartPage.isCartPageDisplayed(), "Cart page was not opened");

        cartPage.proceedToCheckout();
        checkoutPage.placeOrder(PaymentDetails.validTestCard());

        Assert.assertTrue(checkoutPage.isOrderPlacedSuccessfully(), "The order was not confirmed");
    }
}
