package com.Sandy.Aop_demo_pointcuts.aspect;

import org.aspectj.lang.annotation.Pointcut;


public class ApplicationPointCuts {
    @Pointcut("within(com.Sandy.Aop_demo_pointcuts.service..*)")
    public void allServiceMethods() {

    }

    @Pointcut("execution(public * *(..))")
    public void allPublicMethods() {

    }
}
