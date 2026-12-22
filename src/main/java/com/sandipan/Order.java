package com.sandipan;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

//@Component

public class Order {

   public Payment payment;

   public Order( Payment payment){
        this.payment = payment;

        System.out.println("Order service created");

    }





}
