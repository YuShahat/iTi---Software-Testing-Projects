package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ProductsPage;

public class ProductsTest extends BaseTest {

    @Test(description = "TC-010 / TC-013 / TC-014: open Products and add the first product to the cart")
    public void testAddProductToCart() {
        loginAsDefaultUser();
        ProductsPage productsPage = new ProductsPage(driver);

        productsPage.openProducts();
        Assert.assertEquals(productsPage.getPageTitleText(), "ALL PRODUCTS", "Products page was not opened");

        productsPage.addFirstProductToCart();
        Assert.assertTrue(productsPage.isAddedConfirmationDisplayed(),
                "The 'Added!' confirmation should be displayed");

        productsPage.clickContinueShopping();
    }
}
