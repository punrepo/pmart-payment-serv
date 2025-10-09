package com.pmart.pmartpaymentserv.services;

public interface PaymentService {
    String generatePaymentLink(Long orderId);
}