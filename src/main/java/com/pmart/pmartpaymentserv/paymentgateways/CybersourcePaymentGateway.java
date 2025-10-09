package com.pmart.pmartpaymentserv.paymentgateways;

import org.springframework.stereotype.Service;

@Service
public class CybersourcePaymentGateway  implements PaymentGateway{
    @Override
    public String generatePaymentLink() {
        return "";
    }
}