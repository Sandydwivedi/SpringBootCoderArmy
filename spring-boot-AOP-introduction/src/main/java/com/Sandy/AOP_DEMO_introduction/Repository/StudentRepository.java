package com.Sandy.AOP_DEMO_introduction.Repository;

import com.Sandy.AOP_DEMO_introduction.DTO.Student;
import org.springframework.stereotype.Repository;

@Repository
public class StudentRepository {

    public void save(Student student){
        System.out.println("Student saved in repo successfully");
    }
}
