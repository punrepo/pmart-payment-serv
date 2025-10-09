package com.pmart.pmartpaymentserv.controllers;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/payments")
public class PaymentController {
    @PostMapping("/initiate")
    public String initiatePayment(Long orderId){
        return "Payment link for order " + orderId;
    }
}
