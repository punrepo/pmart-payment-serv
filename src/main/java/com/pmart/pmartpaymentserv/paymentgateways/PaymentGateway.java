package com.pmart.pmartpaymentserv.paymentgateways;

import com.pmart.pmartpaymentserv.dtos.PaymentRequestDTO;

public interface PaymentGateway {
    String generatePaymentLink(PaymentRequestDTO paymentRequest);
}