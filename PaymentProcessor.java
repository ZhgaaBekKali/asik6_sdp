package Asik6_sdp;

import java.math.BigDecimal;
import java.util.Objects;

public class PaymentProcessor {
    private PaymentStrategy paymentStrategy;

    public PaymentProcessor(PaymentStrategy paymentStrategy) {
        setPaymentStrategy(paymentStrategy);
    }

    public void setPaymentStrategy(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = Objects.requireNonNull(paymentStrategy, "Payment strategy cannot be null");
    }

    public PaymentResult executePayment(PaymentRequest request) throws PaymentException {
        validateRequest(request);
        return paymentStrategy.processPayment(request);
    }

    private void validateRequest(PaymentRequest request) throws PaymentException {
        if (request == null) {
            throw new PaymentException("Payment request cannot be null");
        }
        if (request.getAmount() == null || request.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new PaymentException("Invalid payment amount");
        }
    }
}