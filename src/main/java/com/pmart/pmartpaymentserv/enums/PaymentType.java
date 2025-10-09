package com.pmart.pmartpaymentserv.enums;

public enum PaymentType {
    ORDER_PAYMENT,        // Standard order checkout
    REFUND,               // For reversing transactions
    TEST_PAYMENT,         // For sandbox/test
    OTHER;                // Future expansion
}
