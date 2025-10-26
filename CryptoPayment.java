package Asik6_sdp;

import java.util.UUID;

public class CryptoPayment implements PaymentStrategy {
    private static final String CRYPTO_PREFIX = "CRYPTO";

    @Override
    public PaymentResult processPayment(PaymentRequest request) throws PaymentException {
        validateCryptoRequest(request);

        System.out.println("Processing cryptocurrency payment for amount: " + request.getAmount());

        String transactionId = generateCryptoTransactionHash();
        boolean isSuccessful = processWithBlockchain(request);

        return new PaymentResult(transactionId, isSuccessful, "Cryptocurrency payment processed");
    }

    private void validateCryptoRequest(PaymentRequest request) throws PaymentException {
        if (request.getCryptoWalletAddress() == null || request.getCryptoWalletAddress().trim().isEmpty()) {
            throw new PaymentException("Crypto wallet address is required");
        }
    }

    private boolean processWithBlockchain(PaymentRequest request) {
        return true;
    }

    private String generateCryptoTransactionHash() {
        return CRYPTO_PREFIX + UUID.randomUUID().toString().replace("-", "").substring(0, 16).toUpperCase();
    }
}