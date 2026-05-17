package com.abhinav.store.controller;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;

import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name = "payment.provider", havingValue = "razorpay")
public class RazorPaymentService implements IPaymentService {
   
    @Override
    public String pay(double amount) {
        String payment = " Razorpay payment successful";
        System.out.println(payment);
        System.out.println("Amount paid: " + amount);
        return payment;
    }
}
