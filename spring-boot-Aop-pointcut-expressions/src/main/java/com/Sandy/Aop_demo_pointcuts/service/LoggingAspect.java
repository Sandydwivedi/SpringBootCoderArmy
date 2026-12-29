package com.Sandy.Aop_demo_pointcuts.service;


import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;


@Component
@Aspect
public class LoggingAspect {

//    @Before("execution(String com.Sandy.Aop_demo_pointcuts.service.StudentService.getStudent(String))")
//    public void logBeforeMethod(){
//        System.out.println("Method Intercepted");
//    }
//
//    @Before("execution(String com.Sandy.Aop_demo_pointcuts.service.StudentService.createStudent(String))")
//    public  void logBeforeMethod2(){
//        System.out.println("Method2 Intercepted");
//    }

    // use of wildcards in above
//    @Before("execution(* com.Sandy.Aop_demo_pointcuts.service.StudentService.get*(*))")
//    public  void logBeforeMethod(){
//        System.out.println("Method2 Intercepted");
  //  }

//    @Before("execution(* com.Sandy.Aop_demo_pointcuts.service..*(..))")
//    public  void logBeforeMethod2(){
//        System.out.println("Method2 Intercepted");
//    }
//


    // we have 5 and many ways to define designators
//    Execution, Within , @annotation , @Bean ,

    // naming a point cut expression

//    @Pointcut("within(com.Sandy.Aop_demo_pointcuts.service..*)")
//    public void allServiceMethods() {
//
//    }
//
//    @Pointcut("execution(public * *(..))")
//    public void allPublicMethods() {
//
//    }

    @Before("com.Sandy.Aop_demo_pointcuts.aspect.ApplicationPointCuts.allServiceMethods() && " +
            "com.Sandy.Aop_demo_pointcuts.aspect.ApplicationPointCuts.allPublicMethods()")
    public void logBeforeMethod() {
        System.out.println("AND Pointcut Intercepted");
    }



}
