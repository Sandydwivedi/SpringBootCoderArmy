package com.Sandy.AOP_DEMO_introduction.service;

import com.Sandy.AOP_DEMO_introduction.DTO.Student;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class ExecutionTimeService implements StudentService{

    private LoggingDecorator loggingDecorator;

    public  ExecutionTimeService(LoggingDecorator loggingDecorator){
        this.loggingDecorator = loggingDecorator;
    }

    @Override
    public void createStudent(Student student) {
        long start = System.currentTimeMillis();
        loggingDecorator.createStudent(student);
        long end = System.currentTimeMillis() -start;
        System.out.println("Execution Time --> "+ end );
    }
}
