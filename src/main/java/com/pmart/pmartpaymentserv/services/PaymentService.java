package com.pmart.pmartpaymentserv.services;

import com.pmart.pmartpaymentserv.dtos.PaymentRequestDTO;

public interface PaymentService {
    String generatePaymentLink(String gateway, PaymentRequestDTO paymentRequest);
}