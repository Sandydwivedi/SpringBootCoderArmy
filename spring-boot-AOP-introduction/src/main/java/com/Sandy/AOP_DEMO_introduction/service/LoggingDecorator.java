package com.Sandy.AOP_DEMO_introduction.service;

import com.Sandy.AOP_DEMO_introduction.DTO.Student;
import org.springframework.stereotype.Component;

@Component

public class LoggingDecorator implements StudentService{
    private  StudentServiceImpl studentServiceImpl;

    public LoggingDecorator(StudentServiceImpl studentServiceImpl){
        this.studentServiceImpl =studentServiceImpl;
    }

    @Override
    public void createStudent(Student student) {
        // Logging logic likho
        LoggingServiceUtils.logStart("StudentServiceImpl","createStudent");


        // save student
        studentServiceImpl.createStudent(student);

        LoggingServiceUtils.logEnd("StudentServiceImpl","createStudent");
    }
}
