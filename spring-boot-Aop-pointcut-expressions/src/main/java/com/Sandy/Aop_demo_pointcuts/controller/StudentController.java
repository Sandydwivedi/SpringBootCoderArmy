package com.Sandy.Aop_demo_pointcuts.controller;

import com.Sandy.Aop_demo_pointcuts.service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/students")
public class StudentController {

     private StudentService studentService;

     public  StudentController(StudentService studentService){
         this.studentService = studentService;
     }

     @GetMapping
    public ResponseEntity<String> getStudent(){
         String s = "Sandipan Dwivedi";
        return ResponseEntity.ok(studentService.getStudent(s));
    }

    @PostMapping
    public ResponseEntity<String> createStudent(){
         String s = "Vipin Dwivedi";
         return  ResponseEntity.ok(studentService.createStudent(s));
    }
}
