package com.sandipan;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.BeanNameAware;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
public class CartService implements BeanNameAware, ApplicationContextAware, DisposableBean
        /*implements InitializingBean*/ {

    Map<Integer,String> mp;

    public CartService(){

        mp = new HashMap<>();
        System.out.println("Cartservice constructor is called");
    }

//    @Override
//    public void afterPropertiesSet() throws Exception {
//        System.out.println("Initializing callbacks , Bean is Ready Now");
//      mp.put(1,"Jatin");
//      mp.put(2,"Sandipan");
//    }

    @PostConstruct
    public  void start1(){
        System.out.println("Initializing callbacks , Bean is Ready Now");
        mp.put(1,"Jatin");
        mp.put(2,"Sandipan");
    }

    @Override
    public void setBeanName(String name) {
        System.out.println("Bean Name is "+ name);
    }

    @Override
    public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
        System.out.println("Application context name is "+ applicationContext.getClass());
    }


    public  void addToCart(){
        System.out.println("Added to cart");
    }


    public String getValue(int key){
        return mp.get(key);
    }


    @Override
    public void destroy() throws Exception {
        mp.clear();
        System.out.println("Bean is getting Destroyed");
    }
}
