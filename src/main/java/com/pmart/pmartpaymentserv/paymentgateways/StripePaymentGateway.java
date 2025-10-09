package com.pmart.pmartpaymentserv.paymentgateways;

import com.pmart.pmartpaymentserv.config.StripeConfig;
import com.pmart.pmartpaymentserv.dtos.PaymentRequestDTO;
import com.pmart.pmartpaymentserv.exceptions.PaymentErrorCode;
import com.pmart.pmartpaymentserv.exceptions.PaymentProcessingException;
import com.stripe.Stripe;
import com.stripe.exception.StripeException;
import com.stripe.model.PaymentLink;
import com.stripe.model.Price;
import com.stripe.model.Product;
import com.stripe.param.PaymentLinkCreateParams;
import com.stripe.param.PriceCreateParams;
import com.stripe.param.ProductCreateParams;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;

@Service("stripe")
@Primary
public class StripePaymentGateway implements PaymentGateway {

    private static final Logger logger = LoggerFactory.getLogger(StripePaymentGateway.class);

    private final StripeConfig stripeConfig;

    public StripePaymentGateway(StripeConfig stripeConfig) {
        this.stripeConfig = stripeConfig;
        Stripe.apiKey = stripeConfig.getSecretKey();
    }

    @Override
    public String generatePaymentLink(PaymentRequestDTO request) {
        // Set your secret key. Remember to switch to your live secret key in production.
        // See your keys here: https://dashboard.stripe.com/apikeys

        String traceId = MDC.get("traceId");
        PaymentLink paymentLink = null;

        ProductCreateParams productCreateParams =
                ProductCreateParams.builder().setName(request.getProductName()).build();

        Product product = null;
        try {
            logger.info("[TraceID: {}] Initiating Stripe payment for amount: {} {}",
                    traceId, request.getAmount(), request.getCurrency());

            product = Product.create(productCreateParams);

            PriceCreateParams priceCreateParams =
                    PriceCreateParams.builder()
                            .setCurrency(request.getCurrency())
                            .setUnitAmount(request.getAmount()) // 10.00
                            .setProduct(product.getId())
                            .build();

            Price price = Price.create(priceCreateParams);

            PaymentLinkCreateParams params =
                    PaymentLinkCreateParams.builder()
                            .addLineItem(
                                    PaymentLinkCreateParams.LineItem.builder()
                                            .setPrice(price.getId())
                                            .setQuantity(request.getQuantity())
                                            .build()
                            )
                            .setAfterCompletion(
                                    PaymentLinkCreateParams.AfterCompletion.builder()
                                            .setRedirect(
                                                    PaymentLinkCreateParams.AfterCompletion.Redirect.builder()
                                                            .setUrl(request.getSuccessRedirectUrl())
                                                            .build()
                                            )
                                            .setType(PaymentLinkCreateParams.AfterCompletion.Type.REDIRECT)
                                            .build()
                            )
                            .build();

            paymentLink = PaymentLink.create(params);
            logger.info("[TraceID: {}] Stripe payment link generated successfully: {}", traceId, paymentLink.getUrl());
        } catch (StripeException ex) {
            logger.error("[TraceID: {}] StripeException occurred: {}", traceId, ex.getMessage(), ex);
            throw new PaymentProcessingException(
                    "Stripe API error: " + ex.getMessage(),
                    "stripe",
                    PaymentErrorCode.STRIPE_ERROR
            );
        } catch (Exception ex) {
            logger.error("[TraceID: {}] Unexpected error during Stripe payment: {}", traceId, ex.getMessage(), ex);
            throw new PaymentProcessingException(
                    "Unexpected Stripe payment error: " + ex.getMessage(),
                    "stripe",
                    PaymentErrorCode.UNKNOWN_ERROR
            );
        }
        return paymentLink.getUrl();//return paymentLink.toString();
    }
}