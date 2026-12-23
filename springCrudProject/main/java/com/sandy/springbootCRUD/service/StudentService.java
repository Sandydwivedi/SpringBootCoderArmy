package com.sandy.springbootCRUD.service;

import com.sandy.springbootCRUD.entity.Student;
import com.sandy.springbootCRUD.repository.StudentRepository;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

   private StudentRepository studentRepository;

   public StudentService(StudentRepository studentRepository){
       this.studentRepository = studentRepository;
   }


    public Student createStudent(Student studentReq){
        // businness logic
        // store to db
        studentReq.setDeleted(false);
        Student studentResp = studentRepository.save(studentReq);
        System.out.println("Inside service");
       return studentResp;
    }



    public Student getStudent(Long id){

       // findByIdAndDeletedFalse
        Optional<Student> studentResp = studentRepository.findByIdAndIsDeletedFalse(id);

        if(studentResp.isPresent()){

             return studentResp.get();
        }
        return null;
    }


    public List<Student> getALLStudent(){

       List<Student> studentList = studentRepository.findAllByIsDeletedFalse();
        return studentList;
    }

    public Student updateStudent(Long id , Student studentreq){
        Optional<Student> existingStudent = studentRepository.findByIdAndIsDeletedFalse(id);

        if(existingStudent.isEmpty()){
            return null;
        }

        Student studentToSave = existingStudent.get();

        studentToSave.setName(studentreq.getName());
        studentToSave.setSubject(studentreq.getSubject());
        studentToSave.setRollNo(studentreq.getRollNo());
        studentToSave.setEmail(studentreq.getEmail());
        studentToSave.setAge(studentreq.getAge());
        studentToSave.setDeleted(false);

       return studentRepository.save(studentToSave);


    }

    public  Boolean deleteStudent(Long id){
       Boolean isStudent = studentRepository.existsById(id);

       if(!isStudent) return false;

       studentRepository.deleteById(id);
       return true;

    }

    public  Boolean deleteStudentSoftly(Long id){

       // get
        // isDeleted = 1;
        // save kar dunga

        Optional<Student> existingStudent = studentRepository.findByIdAndIsDeletedFalse(id);
        if(existingStudent.isEmpty()){
            return false;
        }

        Student studentToSave = existingStudent.get();
        studentToSave.setDeleted(true);

        studentRepository.save(studentToSave);
        return true;

    }
}
