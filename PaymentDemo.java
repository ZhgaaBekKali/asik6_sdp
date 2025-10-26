package Asik6_sdp;

import java.math.BigDecimal;
import java.time.LocalDate;

public class PaymentDemo {
    public static void main(String[] args) {
        try {
            PaymentRequest request = new PaymentRequest.Builder(new BigDecimal("100.00"))
                    .currency("USD")
                    .creditCard("4111111111111111", LocalDate.of(2025, 12, 31))
                    .build();

            PaymentProcessor processor = new PaymentProcessor(new CreditCardPayment());
            PaymentResult result = processor.executePayment(request);

            System.out.println("Payment result: " + result.isSuccess());
            System.out.println("Transaction ID: " + result.getTransactionId());
            System.out.println("Message: " + result.getMessage());

            PaymentRequest paypalRequest = new PaymentRequest.Builder(new BigDecimal("50.00"))
                    .payPal("customer@example.com")
                    .build();

            processor.setPaymentStrategy(new PayPalPayment());
            PaymentResult paypalResult = processor.executePayment(paypalRequest);

            System.out.println("\nPayPal payment result: " + paypalResult.isSuccess());
            System.out.println("Transaction ID: " + paypalResult.getTransactionId());
            
            PaymentStrategy cryptoStrategy = PaymentStrategyFactory.createStrategy(PaymentMethod.CRYPTO);
            processor.setPaymentStrategy(cryptoStrategy);

            PaymentRequest cryptoRequest = new PaymentRequest.Builder(new BigDecimal("75.00"))
                    .crypto("1A1zP1eP5QGefi2DMPTfTL5SLmv7DivfNa")
                    .build();

            PaymentResult cryptoResult = processor.executePayment(cryptoRequest);
            System.out.println("\nCrypto payment result: " + cryptoResult.isSuccess());
            System.out.println("Transaction ID: " + cryptoResult.getTransactionId());

        } catch (PaymentException e) {
            System.err.println("Payment failed: " + e.getMessage());
        }
    }
}