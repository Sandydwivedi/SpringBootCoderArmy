package com.sandy.springbootdemo1;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class PaymentGateway {
    private  String type;
    private  int retryCount;
    private Boolean isEnabled;
    private int timeOut;


//    public PaymentGateway(@Value("${PaymentGateway.type}") String type, @Value("${PaymentGateway.retryCount}") int retryCount) {
//        this.type = type;
//        this.retryCount = retryCount;
//    }

    private PaymentProperties paymentProperties;

    public PaymentGateway (PaymentProperties paymentProperties){
        this.paymentProperties = paymentProperties;
    }

    public String getType() {
        return paymentProperties.getType();
    }


//    public void setType(String type) {
//        this.type = type;
//    }

    public int getRetryCount() {
        return paymentProperties.getRetryCount();
    }

//    public void setRetryCount(int retryCount) {
//        this.retryCount = retryCount;
//    }

    public Boolean getEnabled(){
        return paymentProperties.isEnabled();
    }

    public  int getTimeOut(){
        return paymentProperties.getTimeout();
    }

    public void print(){
        System.out.println(getRetryCount());
        System.out.println(getType());
        System.out.println(getEnabled());
        System.out.println(getTimeOut());
    }

}
