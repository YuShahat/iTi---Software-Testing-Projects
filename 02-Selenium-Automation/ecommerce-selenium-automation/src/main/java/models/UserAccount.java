package models;

/**
 * Data needed to register a new account on the site.
 */
public record UserAccount(
        String name,
        String email,
        String password,
        String firstName,
        String lastName,
        String birthDay,
        String birthMonth,
        String birthYear,
        String company,
        String address,
        String address2,
        String country,
        String state,
        String city,
        String zipcode,
        String mobileNumber) {

    /** A new user with a unique email, so the test can be re-run without conflicts. */
    public static UserAccount random() {
        String unique = String.valueOf(System.currentTimeMillis());
        return new UserAccount(
                "Youssef",
                "youssef." + unique + "@example.com",
                "SecurePass123",
                "Youssef",
                "Shahat",
                "10", "May", "1998",
                "E-Commerce Testing",
                "12 Test Street",
                "Apartment 4",
                "Canada",
                "Ontario",
                "Toronto",
                "M5V 2T6",
                "4165550123");
    }
}
