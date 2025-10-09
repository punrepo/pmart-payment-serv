package com.pmart.pmartpaymentserv.paymentgateways;

import org.springframework.stereotype.Service;

@Service("cybersource")
public class CybersourcePaymentGateway  implements PaymentGateway{
    @Override
    public String generatePaymentLink() {
        return "";
    }
}