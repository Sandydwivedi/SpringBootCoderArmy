package com.Sandy.Aop_demo_advice.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class LoggingAspect {
//
//    @Before("execution(String com.Sandy.Aop_demo_advice.Service.StudentService.createStudent())")
//    public void LogBefore(JoinPoint joinPoint){
//        System.out.println("Student is going is to be saved");
//
//       Object[] arr =  joinPoint.getArgs();
//
//
////        boolean allowed = false;
////
////        if(!allowed){
////            throw new RuntimeException("Method execution not allowed");
////        }
//    }
//
//
//
//    @AfterReturning(
//            value = "execution(String com.Sandy.Aop_demo_advice.Service.StudentService.createStudent())",
//            returning = "result"
//    )
//    public void LogAfter(String result){
//        System.out.println(result + "OK");
//
//    }
//
//
//    @AfterThrowing(
//            value = "execution(String com.Sandy.Aop_demo_advice.Service.StudentService.createStudent())",
//            throwing = "exception"
//    )
//    public void LogAfterThrowingMethod(Throwable exception){
//        System.out.println("Exception type :"+ exception.getClass().getName());
//        System.out.println("Exception Message :"+ exception.getMessage());
//
//    }
//
//
//    @After(
//            value = "execution(String com.Sandy.Aop_demo_advice.Service.StudentService.createStudent())"
//    )
//    public void LogAfterMethod(){
//        System.out.println("LogAfter Method is called");
//
//
//    }


    @Around(
            value = "execution(String com.Sandy.Aop_demo_advice.Service.StudentService.createStudent())"
    )
    public String LogAroundMethod(ProceedingJoinPoint joinPoint) throws Throwable {
        System.out.println("Before Method is called");
        System.out.println("Starting :"+joinPoint.getSignature().getName());

        try{
            String result =  (String) joinPoint.proceed();
            System.out.println("Execution successful");
            return result;
        }


        catch (Exception e){
            System.out.println("Execution Failed: "+ e.getMessage());
            throw  e;

        }

        finally {
            System.out.println("Execution Completed");
        }

    }






}
