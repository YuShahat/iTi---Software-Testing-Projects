package tests;

import clients.ProductsClient;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ProductsApiTests {

    private final ProductsClient productsClient = new ProductsClient();

    @Test(description = "Verify products list API")
    public void getProductsList() {

        Response response = productsClient.getProductsList();

        Assert.assertEquals(response.getStatusCode(), 200, "Expected HTTP status code 200");

        JsonPath json = response.jsonPath();

        Assert.assertEquals(json.getInt("responseCode"), 200, "API responseCode should be 200");
        Assert.assertFalse(json.getList("products").isEmpty(), "Response should contain products");

        // Product with id 1
        Assert.assertEquals(json.getString("products.find { it.id == 1 }.name"), "Blue Top");
        Assert.assertEquals(json.getString("products.find { it.id == 1 }.price"), "Rs. 500");

        // Each product should carry brand and category data
        Assert.assertNotNull(json.getString("products[0].brand"), "Product should have a brand");
        Assert.assertNotNull(json.get("products[0].category"), "Product should have a category");
    }

    @Test(description = "Verify product search API")
    public void searchProduct() {

        Response response = productsClient.searchProduct("top");

        Assert.assertEquals(response.getStatusCode(), 200, "Expected HTTP status code 200");

        JsonPath json = response.jsonPath();

        Assert.assertEquals(json.getInt("responseCode"), 200, "API responseCode should be 200");
        Assert.assertFalse(json.getList("products").isEmpty(), "Search response should contain products");
        Assert.assertTrue(
                response.getBody().asString().toLowerCase().contains("top"),
                "Search response should contain products related to 'top'"
        );
    }

    @Test(description = "Search product with empty search term")
    public void searchProductWithEmptySearchTerm() {

        Response response = productsClient.searchProduct("");

        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertEquals(response.jsonPath().getInt("responseCode"), 200);
    }

    @Test(description = "Verify brands list API")
    public void getBrandsList() {

        Response response = productsClient.getBrandsList();

        Assert.assertEquals(response.getStatusCode(), 200, "Expected HTTP status code 200");

        JsonPath json = response.jsonPath();

        Assert.assertEquals(json.getInt("responseCode"), 200, "API responseCode should be 200");
        Assert.assertFalse(json.getList("brands").isEmpty(), "Response should contain brands");
        Assert.assertNotNull(json.get("brands[0].id"), "Brands should contain IDs");
        Assert.assertNotNull(json.getString("brands[0].brand"), "Brands should contain brand names");
    }
}
