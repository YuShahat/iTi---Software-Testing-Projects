package clients;

import apiConfig.BaseApi;
import endpoints.Routes;
import io.restassured.response.Response;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Map;

/** Calls the account endpoints (create and delete). */
public class AccountClient extends BaseApi {

    public Response createAccount(Map<String, String> form) {
        return getRequestSpecification()
                .formParams(form)
                .when()
                .post(Routes.CREATE_ACCOUNT);
    }

    public Response deleteAccount(String email, String password) {

        String body = "email=" + URLEncoder.encode(email, StandardCharsets.UTF_8)
                + "&password=" + URLEncoder.encode(password, StandardCharsets.UTF_8);

        return getRequestSpecification()
                .contentType("application/x-www-form-urlencoded")
                .body(body)
                .when()
                .delete(Routes.DELETE_ACCOUNT);
    }
}
