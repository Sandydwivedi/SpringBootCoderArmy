package com.Sandy.Spring_JDBC.service;


import com.Sandy.Spring_JDBC.model.Student;
import com.Sandy.Spring_JDBC.repository.StudentRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    private StudentRepository studentRepository;

    public  StudentService (StudentRepository studentRepository){

        this.studentRepository = studentRepository;
    }


    @Transactional
    public void  createStudent(Student student){
        studentRepository.createStudent(student);
    }

    @Transactional
    public void deleteStudent(Student student, Long id){

       Student student1 = studentRepository.findById(id);

       if(student1==null){
           throw  new RuntimeException("Student Not found");
       }

       studentRepository.deleteStudent(student1);

    }


    @Transactional
    public  Student getStudentById(Long id){
        return studentRepository.findById(id);
    }


    @Transactional
    public void updateStudent(Student student, Long id){
        Student student1 = studentRepository.findById(id);

        if(student1==null){
            throw  new RuntimeException("Student Not found");
        }

        student1.setName(student.getName());
        student1.setEmail(student.getEmail());
        student1.setAge(student.getAge());
        student1.setMonitor(student.getMonitor());





    }
}
