package com.Sandy.Spring_JDBC.service;


import com.Sandy.Spring_JDBC.model.Student;
import com.Sandy.Spring_JDBC.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    private StudentRepository studentRepository;

    public  StudentService (StudentRepository studentRepository){
        this.studentRepository = studentRepository;
    }

    public void  createStudent(Student student){
        studentRepository.createStudent(student);
    }

    public void updateStudent(Student student, Long id){
        studentRepository.updateStudent(student,id);
    }

    public void deleteStudent(Student student, Long id){
        studentRepository.deleteStudent(id);
    }

    public List<Student> getAllStudents(){
        return studentRepository.getStudents();
    }

    public  Student getStudentById(Long id){
        return studentRepository.getStudentById(id);
    }
}
