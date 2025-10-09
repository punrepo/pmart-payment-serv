package com.pmart.pmartpaymentserv.dtos;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import com.pmart.pmartpaymentserv.enums.PaymentType;
import jakarta.validation.constraints.NotNull;


/*
    PaymentRequestDTO is a Data Transfer Object (DTO) that encapsulates the details required to initiate a payment.
    It includes fields for product name, amount, currency, success redirect URL, and optional fields like description and customer email for future expansion
    The class is designed to be immutable and uses the Builder pattern for flexible and readable object creation.
    Key Features:
        1. Easily configurable via request input.
        2. Immutable once created.
        3. Future-proof with optional fields.
        4. DTO can be reused across multiple services or mocked in tests.
        5. Keeps our business logic independent of Any PGW API models, loose coupling.
        6. DTO can include validation annotations if needed (e.g., @NotNull, @Size) to enforce data integrity at the API boundary.

 */

@JsonDeserialize(builder = PaymentRequestDTO.Builder.class)
public class PaymentRequestDTO {

    @NotNull(message = "Product name is required")
    private final String productName;

    @NotNull(message = "Amount is required")
    private final Long amount;

    @NotNull(message = "Currency is required")
    private final String currency;

    @NotNull(message = "Success redirect URL is required")
    private final String successRedirectUrl;

    @NotNull(message = "Payment type is required")
    private final PaymentType paymentType;

    //optional
    private final String description;
    private final String customerEmail;
    private final Long orderId; // depending on field :'payment type'
    private final Long quantity;


    private PaymentRequestDTO(Builder builder) {
        this.productName = builder.productName;
        this.amount = builder.amount;
        this.currency = builder.currency;
        this.successRedirectUrl = builder.successRedirectUrl;
        this.description = builder.description;
        this.customerEmail = builder.customerEmail;
        this.orderId = builder.orderId;
        this.quantity = builder.quantity;
        this.paymentType = builder.paymentType;
    }

    // Getters only (for immutability)
    public String getProductName() { return productName; }
    public Long getAmount() { return amount; }
    public String getCurrency() { return currency; }
    public String getSuccessRedirectUrl() { return successRedirectUrl; }
    public String getDescription() { return description; }
    public String getCustomerEmail() { return customerEmail; }
    public Long getOrderId() { return orderId; }
    public Long getQuantity() { return quantity; }
    public PaymentType getPaymentType() { return paymentType; }
    //  Builder Pattern
    @JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        private String productName;
        private Long amount;
        private String currency;
        private String successRedirectUrl;
        private String description;
        private String customerEmail;
        private Long orderId;
        private Long quantity;
        private PaymentType paymentType;

        public Builder productName(String productName) {
            this.productName = productName;
            return this;
        }

        public Builder amount(Long amount) {
            this.amount = amount;
            return this;
        }

        public Builder currency(String currency) {
            this.currency = currency;
            return this;
        }

        public Builder successRedirectUrl(String successRedirectUrl) {
            this.successRedirectUrl = successRedirectUrl;
            return this;
        }

        public Builder description(String description) {
            this.description = description;
            return this;
        }

        public Builder customerEmail(String customerEmail) {
            this.customerEmail = customerEmail;
            return this;
        }

        public Builder orderId(Long orderId) {
            this.orderId = orderId;
            return this;
        }

        public Builder quantity(Long quantity) {
            this.quantity = quantity;
            return this;
        }

        public Builder paymentType(PaymentType paymentType) {
            this.paymentType = paymentType;
            return this;
        }

        public PaymentRequestDTO build() {
            return new PaymentRequestDTO(this);
        }
    }
}