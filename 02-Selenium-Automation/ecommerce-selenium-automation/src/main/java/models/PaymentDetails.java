package models;

/**
 * Card details used on the payment page (test data only).
 */
public record PaymentDetails(
        String nameOnCard,
        String cardNumber,
        String cvc,
        String expiryMonth,
        String expiryYear) {

    public static PaymentDetails validTestCard() {
        return new PaymentDetails("Youssef Shahat", "4111111111111111", "123", "12", "2030");
    }
}
