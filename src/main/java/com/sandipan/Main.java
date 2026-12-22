package com.sandipan;

import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        //ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);


        ConfigurableApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
//        Order orderservice = context.getBean(Order.class);
 //       Payment paymentService = context.getBean(Payment.class);


       CartService cartService = context.getBean(CartService.class);
        System.out.println(cartService.getValue(2));
        cartService.addToCart();

        context.close();


    }
}