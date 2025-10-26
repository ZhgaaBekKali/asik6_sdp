package Asik6_sdp;

public class PaymentStrategyFactory {
    private PaymentStrategyFactory() {}

    public static PaymentStrategy createStrategy(PaymentMethod method) {
        switch (method) {
            case CREDIT_CARD:
                return new CreditCardPayment();
            case PAYPAL:
                return new PayPalPayment();
            case CRYPTO:
                return new CryptoPayment();
            default:
                throw new IllegalArgumentException("Unsupported payment method: " + method);
        }
    }
}