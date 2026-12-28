package com.Sandy.AOP_DEMO_introduction.service;

import com.Sandy.AOP_DEMO_introduction.DTO.Student;
import com.Sandy.AOP_DEMO_introduction.Repository.StudentRepository;
import org.springframework.context.annotation.Configuration;

@Configuration
public class StudentServiceImpl implements StudentService{

    private  StudentRepository studentRepository;

    public  StudentServiceImpl(StudentRepository studentRepository){
        this.studentRepository = studentRepository;

    }

    public  void createStudent(Student student){

//        LoggingServiceUtils.logStart("StudentService","createStudent");
        try{ Thread.sleep(3000);}
        catch (Exception e){}

          studentRepository.save(student);
       // LoggingServiceUtils.logEnd("StudentService","createStudent");
    }
}
