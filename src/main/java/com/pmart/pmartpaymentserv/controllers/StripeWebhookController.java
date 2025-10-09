package com.pmart.pmartpaymentserv.controllers;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/payments/v1")
public class StripeWebhookController
{
    @PostMapping("/stripeWebhook")
    public void webhook(@RequestBody Object object)
    {
        org.slf4j.LoggerFactory.getLogger(StripeWebhookController.class).info("Received webhook payload: {}", object);
    }
}