package org.example;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
@Lazy// jab zarurat ho to tabi object create kero ek dam se IOC up hone create nhi hona hain;
public class PaymentService {
    OrderService orderService;
    public PaymentService(OrderService orderService) {
        this.orderService = orderService;
        System.out.println("Payment service created");
    }
    public void Pay()
    {
        System.out.println("Payment Done");
        orderService.getOrderDetails();
    }
}
