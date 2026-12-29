package com.Sandy.Aop_demo_pointcuts.service;

import com.Sandy.Aop_demo_pointcuts.annotation.TrackExecutionTime;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    @TrackExecutionTime(
            warnAfter = 1500,
            operation = "Creating new Student"
    )

    public String createStudent(String s) throws RuntimeException{

        try{
            Thread.sleep(2000);
        }
        catch (Exception e){};
        System.out.println("Student Created successfully");
        return s;
    }


    // i want to use my custom annotation for getStudent Method
    @TrackExecutionTime(
            warnAfter = 2000,
            operation = "Get Student Data"
    )
    public String getStudent(String s) throws RuntimeException {
         try{
             Thread.sleep(2000);
         }
         catch (Exception e){};

        System.out.println("Student fetched successfully");
        return s;
    }
}
