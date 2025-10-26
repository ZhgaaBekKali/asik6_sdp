package Asik6_sdp;

public interface PaymentStrategy {
    PaymentResult processPayment(PaymentRequest request) throws PaymentException;
}