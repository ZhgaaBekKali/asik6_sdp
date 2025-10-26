package Asik6_sdp;

import java.time.LocalDateTime;

public class PaymentResult {
    private final String transactionId;
    private final boolean success;
    private final String message;
    private final LocalDateTime timestamp;

    public PaymentResult(String transactionId, boolean success, String message) {
        this.transactionId = transactionId;
        this.success = success;
        this.message = message;
        this.timestamp = LocalDateTime.now();
    }

    public String getTransactionId() { return transactionId; }
    public boolean isSuccess() { return success; }
    public String getMessage() { return message; }
    public LocalDateTime getTimestamp() { return timestamp; }

    @Override
    public String toString() {
        return String.format("PaymentResult{transactionId='%s', success=%s, message='%s', timestamp=%s}",
                transactionId, success, message, timestamp);
    }
}