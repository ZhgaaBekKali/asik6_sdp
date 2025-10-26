package Asik6_sdp;

public class PayPalPayment implements PaymentStrategy {

    @Override
    public PaymentResult processPayment(PaymentRequest request) throws PaymentException {
        validatePayPalRequest(request);

        System.out.println("Processing PayPal payment for amount: " + request.getAmount());

        String transactionId = "PP" + System.currentTimeMillis();
        boolean isSuccessful = processWithPayPalAPI(request);

        return new PaymentResult(transactionId, isSuccessful, "PayPal payment processed");
    }

    private void validatePayPalRequest(PaymentRequest request) throws PaymentException {
        if (request.getPayPalEmail() == null || request.getPayPalEmail().trim().isEmpty()) {
            throw new PaymentException("PayPal email is required");
        }
    }

    private boolean processWithPayPalAPI(PaymentRequest request) {
        return true;
    }
}