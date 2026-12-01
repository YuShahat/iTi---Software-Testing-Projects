package clients;

import apiConfig.BaseApi;
import endpoints.Routes;
import io.restassured.response.Response;

/** Calls the products, search and brands endpoints. */
public class ProductsClient extends BaseApi {

    public Response getProductsList() {
        return getRequestSpecification()
                .when()
                .get(Routes.PRODUCTS_LIST);
    }

    public Response searchProduct(String searchTerm) {
        return getRequestSpecification()
                .formParam("search_product", searchTerm)
                .when()
                .post(Routes.SEARCH_PRODUCT);
    }

    public Response getBrandsList() {
        return getRequestSpecification()
                .when()
                .get(Routes.BRANDS_LIST);
    }
}
