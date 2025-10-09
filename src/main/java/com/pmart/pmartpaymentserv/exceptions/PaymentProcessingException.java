package com.pmart.pmartpaymentserv.exceptions;

/*
    * Custom exception for handling payment processing errors.
    * Keeps exception type unified (all payment errors funnel here)
    * Optionally carries an error code for consistent API responses.
 */
public class PaymentProcessingException extends RuntimeException {
    private final String gateway;
    private final PaymentErrorCode errorCode;

    public PaymentProcessingException(String message, String gateway, PaymentErrorCode errorCode) {
        super(message);
        this.gateway = gateway;
        this.errorCode = errorCode;
    }

    public String getGateway() {
        return gateway;
    }

    public PaymentErrorCode getErrorCode() {
        return errorCode;
    }
}