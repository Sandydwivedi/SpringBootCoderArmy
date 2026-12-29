package com.Sandy.Aop_demo_advice.Service;

import org.springframework.stereotype.Service;

@Service
public class StudentService {

    public  String createStudent(){
        System.out.println("Student Saved");
       throw  new RuntimeException("Some error occured");


       //  if runtime exception aata to @afterRetruning kaam ni krta

//        try {
//            throw  new RuntimeException("Some error occured");
//        }
//        catch (Exception e){}
//
//
//       return "Student saved";
    }
}
