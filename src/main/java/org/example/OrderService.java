package org.example;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component

public class OrderService {
    PaymentService paymentService;
    public OrderService(@Lazy PaymentService paymentService) {
        this.paymentService = paymentService;
        System.out.println("Order service created");
    }
    public void placeOrder()
    {
        paymentService.Pay();
        System.out.println("Order placed");
    }
    public void getOrderDetails()
    {
        System.out.println("order Details");
    }
}
