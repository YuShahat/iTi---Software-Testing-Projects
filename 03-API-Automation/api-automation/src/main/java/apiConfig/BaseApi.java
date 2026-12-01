package apiConfig;

import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;

public class BaseApi {

    // Can be overridden from the command line: mvn test -DbaseUrl=https://other-host
    protected static final String BASE_URL =
            System.getProperty("baseUrl", "https://automationexercise.com");

    protected RequestSpecification getRequestSpecification() {

        return RestAssured
                .given()
                .baseUri(BASE_URL)
                .header("Accept", "application/json");
    }
}
