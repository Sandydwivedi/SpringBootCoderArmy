package com.Sandy.AOP_DEMO_introduction.service;


// aise hi multiple utils bana skte hai timeresponse, secutity sab ka

public class LoggingServiceUtils {

    public static void logStart(String className, String methodName){

        System.out.println("Executing --> "+className+" : "+methodName);

    }

    public static void logEnd(String className, String methodName){

        System.out.println("Finishing --> "+className+" : "+methodName);

    }
}
