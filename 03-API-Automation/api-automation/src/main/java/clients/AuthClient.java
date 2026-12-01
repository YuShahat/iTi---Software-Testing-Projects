package clients;

import apiConfig.BaseApi;
import endpoints.Routes;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

/** Calls the login verification endpoint. */
public class AuthClient extends BaseApi {

    /** Pass null for email or password to leave that parameter out of the request. */
    public Response verifyLogin(String email, String password) {

        RequestSpecification request = getRequestSpecification();

        if (email != null) {
            request.formParam("email", email);
        }
        if (password != null) {
            request.formParam("password", password);
        }

        return request.when().post(Routes.VERIFY_LOGIN);
    }
}
