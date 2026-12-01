package tests;

import clients.AccountClient;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import payloads.PayloadData;

public class AccountApiTests {

    private static final String PASSWORD = "Test@12345";

    private final AccountClient accountClient = new AccountClient();

    @Test(description = "Verify account creation API")
    public void createAccount() {

        String email = PayloadData.uniqueEmail();

        Response response = accountClient.createAccount(PayloadData.createAccountForm(email, PASSWORD));

        // Clean-up so the test does not leave accounts behind on the shared site
        accountClient.deleteAccount(email, PASSWORD);

        Assert.assertEquals(response.getStatusCode(), 200, "Expected HTTP status code 200");
        Assert.assertEquals(response.jsonPath().getInt("responseCode"), 201, "Account should be created");
    }
}
