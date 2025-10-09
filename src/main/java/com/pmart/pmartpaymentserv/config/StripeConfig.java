package com.pmart.pmartpaymentserv.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

/**
 *  Configuration class to hold Stripe API keys, from application properties.(which are set as environment variables in production).
 *  This project uses this StripeConfig for credentials (it's a clean separation of config).
 */
@Configuration
public class StripeConfig {

    @Value("${stripe.secretKey}")
    private String secretKey;

    @Value("${stripe.publicKey}")
    private String publicKey;

    public String getSecretKey() {
        return secretKey;
    }

    public String getPublicKey() {
        return publicKey;
    }
}