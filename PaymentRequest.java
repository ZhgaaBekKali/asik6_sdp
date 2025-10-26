package Asik6_sdp;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;

public class PaymentRequest {
    private final BigDecimal amount;
    private final String currency;
    private final String creditCardNumber;
    private final LocalDate expiryDate;
    private final String payPalEmail;
    private final String cryptoWalletAddress;

    private PaymentRequest(Builder builder) {
        this.amount = builder.amount;
        this.currency = builder.currency;
        this.creditCardNumber = builder.creditCardNumber;
        this.expiryDate = builder.expiryDate;
        this.payPalEmail = builder.payPalEmail;
        this.cryptoWalletAddress = builder.cryptoWalletAddress;
    }

    public BigDecimal getAmount() { return amount; }
    public String getCurrency() { return currency; }
    public String getCreditCardNumber() { return creditCardNumber; }
    public LocalDate getExpiryDate() { return expiryDate; }
    public String getPayPalEmail() { return payPalEmail; }
    public String getCryptoWalletAddress() { return cryptoWalletAddress; }

    public static class Builder {
        private final BigDecimal amount;
        private String currency = "USD";
        private String creditCardNumber;
        private LocalDate expiryDate;
        private String payPalEmail;
        private String cryptoWalletAddress;

        public Builder(BigDecimal amount) {
            this.amount = Objects.requireNonNull(amount, "Amount cannot be null");
        }

        public Builder currency(String currency) {
            this.currency = currency;
            return this;
        }

        public Builder creditCard(String creditCardNumber, LocalDate expiryDate) {
            this.creditCardNumber = creditCardNumber;
            this.expiryDate = expiryDate;
            return this;
        }

        public Builder payPal(String email) {
            this.payPalEmail = email;
            return this;
        }

        public Builder crypto(String walletAddress) {
            this.cryptoWalletAddress = walletAddress;
            return this;
        }

        public PaymentRequest build() {
            return new PaymentRequest(this);
        }
    }
}