package org.example;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;


public class Main {
    static void main() {

        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        OrderService order = context.getBean(OrderService.class); // yahan muje zarurat padi tabi object create hoga;
        System.out.println("payment service not started");
        order.placeOrder();
        //PaymentService paymentService = context.getBean(PaymentService.class);
    }
}
