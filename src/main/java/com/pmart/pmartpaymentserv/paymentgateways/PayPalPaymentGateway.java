package com.pmart.pmartpaymentserv.paymentgateways;

import org.springframework.stereotype.Service;

@Service
public class PayPalPaymentGateway implements PaymentGateway{
    @Override
    public String generatePaymentLink() {
        return "";
    }
}

