package com.Sandy.Aop_demo_pointcuts.annotation;

import java.lang.annotation.*;

// marker annotation
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface TrackExecutionTime {

    // kab warn krna hai
    long warnAfter() default 2000;

    // kya operation karana hai default khali hai
    String operation() default "";
}
