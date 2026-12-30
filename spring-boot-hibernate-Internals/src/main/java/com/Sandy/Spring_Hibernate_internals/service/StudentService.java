package com.Sandy.Spring_Hibernate_internals.service;


import com.Sandy.Spring_Hibernate_internals.model.Student;
import com.Sandy.Spring_Hibernate_internals.repository.StudentRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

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

        // agar deatch kr diya student1 ko wo persistent context
        // se hat jaayega phir uske changes db me nhi jaayenge


        studentRepository.detach(student1);

       Student studentAttachedwala =  studentRepository.attachAgain(student1);

// now flush se pura context db me db me store hota hai
// baar baar krna nhi chahiye last me karo abhi dekhne k liye aisa kr rhe

        // ab har changes k liye db me update method chalega which is not a good practise
        studentAttachedwala.setName(student.getName());
        studentRepository.flush();

        studentAttachedwala.setEmail(student.getEmail());
        studentRepository.flush();


        studentAttachedwala.setAge(student.getAge());
        studentRepository.flush();

        studentAttachedwala.setMonitor(student.getMonitor());
        studentRepository.flush();





    }
}
