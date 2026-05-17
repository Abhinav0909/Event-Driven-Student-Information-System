package com.abhinav.store.controller;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name = "payment.provider", havingValue = "stripe")
public class StripePaymentService implements IPaymentService {
    @Override
    public String pay(double amount) {
        String payment = " Stripe payment successful";
        System.out.println(payment);
        System.out.println("Amount paid: " + amount);
        return payment;
    }

}
