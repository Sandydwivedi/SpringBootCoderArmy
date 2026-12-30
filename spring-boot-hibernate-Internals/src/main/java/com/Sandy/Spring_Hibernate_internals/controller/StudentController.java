package com.Sandy.Spring_Hibernate_internals.controller;


import com.Sandy.Spring_Hibernate_internals.model.Student;
import com.Sandy.Spring_Hibernate_internals.service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/student")
public class StudentController {

    private final StudentService studentService;

    public  StudentController(StudentService studentService){
        this.studentService = studentService;

    }


    @PostMapping
    public ResponseEntity<String> createStudent(@RequestBody Student student){
        studentService.createStudent(student);
        return ResponseEntity.ok("Done");

    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateStudent(@RequestBody Student student, @PathVariable Long id){
        studentService.updateStudent(student,id);
        return ResponseEntity.ok("Done");

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudent(@RequestBody Student student, @PathVariable Long id){
        studentService.deleteStudent(student,id);
        return ResponseEntity.ok("Done");

    }

//    @GetMapping
//    public ResponseEntity<List<Student>> getAllStudent(){
//        List<Student> studentList = studentService.getAllStudents();
//        return ResponseEntity.ok(studentList);
//    }

    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable Long id){
        Student student = studentService.getStudentById(id);
        return ResponseEntity.ok(student);
    }
}
