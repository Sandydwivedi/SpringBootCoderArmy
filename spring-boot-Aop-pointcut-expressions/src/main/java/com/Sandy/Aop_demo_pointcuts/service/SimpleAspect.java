package com.Sandy.Aop_demo_pointcuts.service;

import com.Sandy.Aop_demo_pointcuts.annotation.TrackExecutionTime;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class SimpleAspect {


    @Around("@annotation(trackExecutionTime)")
    public Object measureExecutionTime(ProceedingJoinPoint JoinPoint,
                                       TrackExecutionTime trackExecutionTime) throws Throwable {

      long startTime = System.currentTimeMillis();

      try{
          return JoinPoint.proceed();
      }

      finally {
          long endTime = System.currentTimeMillis();
          long totalDuration = endTime - startTime;

          String operation = trackExecutionTime.operation();

          if(operation.isBlank()){
              operation =JoinPoint.getSignature().getName();
          }

          String methodName = JoinPoint.getSignature().getName();

          long warnAfterThreshold = trackExecutionTime.warnAfter();

          if(totalDuration >= warnAfterThreshold){
              System.out.println("Slow operation alert "+
                      "Time taken by "+
                      methodName +" "+totalDuration);
          }

          else {
              System.out.println("Time taken by " +
                      methodName + " " + totalDuration);
          }
      }


    }
}
