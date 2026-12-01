package payloads;

import java.util.LinkedHashMap;
import java.util.Map;

public class PayloadData {

    private PayloadData() {
        // Utility class
    }

    /** A new email on every call, so the account can be created again on the next run. */
    public static String uniqueEmail() {
        return "api.test." + System.currentTimeMillis() + "@example.com";
    }

    public static Map<String, String> createAccountForm(String email, String password) {

        Map<String, String> form = new LinkedHashMap<>();

        form.put("name", "API Test User");
        form.put("email", email);
        form.put("password", password);
        form.put("title", "Mr");
        form.put("birth_date", "15");
        form.put("birth_month", "5");
        form.put("birth_year", "1998");
        form.put("firstname", "API");
        form.put("lastname", "Test");
        form.put("company", "Automation Project");
        form.put("address1", "Test Address");
        form.put("address2", "Test Address 2");
        form.put("country", "India");
        form.put("zipcode", "12345");
        form.put("state", "Test State");
        form.put("city", "Test City");
        form.put("mobile_number", "01000000000");

        return form;
    }
}
