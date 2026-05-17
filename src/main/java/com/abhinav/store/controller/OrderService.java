package com.abhinav.store.controller;

import org.springframework.stereotype.Component;

@Component
public class OrderService {
    private IPaymentService paymentService;
    public OrderService(IPaymentService paymentService) {
        this.paymentService = paymentService;
    }
public void placeOrder() {
    paymentService.pay( 100.0);
}
}
