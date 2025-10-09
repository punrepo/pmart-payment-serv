package com.pmart.pmartpaymentserv.paymentgateways;

import com.pmart.pmartpaymentserv.dtos.PaymentRequestDTO;
import org.springframework.stereotype.Service;

@Service("cybersource")
public class CybersourcePaymentGateway  implements PaymentGateway{
    @Override
    public String generatePaymentLink(PaymentRequestDTO paymentRequest) {
        return "";
    }
}