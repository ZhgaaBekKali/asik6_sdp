package Asik6_sdp;

import java.util.UUID;

public class CreditCardPayment implements PaymentStrategy {
    private static final String CREDIT_CARD_PREFIX = "CC";

    @Override
    public PaymentResult processPayment(PaymentRequest request) throws PaymentException {
        validateCreditCardRequest(request);

        System.out.println("Processing credit card payment for amount: " + request.getAmount());

        String transactionId = generateTransactionId();
        boolean isSuccessful = processWithCreditCardGateway(request);

        return new PaymentResult(transactionId, isSuccessful, "Credit card payment processed");
    }

    private void validateCreditCardRequest(PaymentRequest request) throws PaymentException {
        if (request.getCreditCardNumber() == null || request.getCreditCardNumber().trim().isEmpty()) {
            throw new PaymentException("Credit card number is required");
        }
        if (request.getExpiryDate() == null) {
            throw new PaymentException("Expiry date is required");
        }
    }

    private boolean processWithCreditCardGateway(PaymentRequest request) {
        return true;
    }

    private String generateTransactionId() {
        return CREDIT_CARD_PREFIX + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }
}