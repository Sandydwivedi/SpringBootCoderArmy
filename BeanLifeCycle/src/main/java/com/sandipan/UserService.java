package com.sandipan;

import org.springframework.beans.BeansException;
import org.springframework.beans.factory.BeanNameAware;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Component;

import java.sql.SQLOutput;

//@Component()
public class UserService implements BeanNameAware , ApplicationContextAware {

    public  UserService(){
        System.out.println("User Service constructor called");
    }

    @Override
    public void setBeanName(String name) {
        System.out.println("Bean Name is "+ name);
    }

    @Override
    public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
        System.out.println("Application context name is "+ applicationContext.getClass());
    }

    // bean creation and calling beans k beech me kuch aur hoga
   public  void addToCart(){
       System.out.println("Added to cart");
   }
}
