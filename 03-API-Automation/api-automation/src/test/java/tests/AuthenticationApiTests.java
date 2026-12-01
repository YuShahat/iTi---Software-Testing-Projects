package tests;

import clients.AuthClient;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AuthenticationApiTests {

    // The API always answers with HTTP 200 and puts its own status in "responseCode"
    // (see BUG-001 and BUG-002 in docs/Test_Documentation.xlsx).

    private final AuthClient authClient = new AuthClient();

    @Test(description = "Verify login with invalid credentials")
    public void loginWithInvalidCredentials() {

        Response response = authClient.verifyLogin("invalid@example.com", "wrongpassword");

        Assert.assertEquals(response.statusCode(), 200);
        Assert.assertEquals(response.jsonPath().getInt("responseCode"), 404);
        Assert.assertEquals(response.jsonPath().getString("message"), "User not found!");
    }

    @Test(description = "Verify login with missing email")
    public void loginWithMissingEmail() {

        Response response = authClient.verifyLogin(null, "test123");

        Assert.assertEquals(response.statusCode(), 200);
        Assert.assertEquals(response.jsonPath().getInt("responseCode"), 400);
    }

    @Test(description = "Verify login with missing password")
    public void loginWithMissingPassword() {

        Response response = authClient.verifyLogin("test@example.com", null);

        Assert.assertEquals(response.statusCode(), 200);
        Assert.assertEquals(response.jsonPath().getInt("responseCode"), 400);
    }
}
