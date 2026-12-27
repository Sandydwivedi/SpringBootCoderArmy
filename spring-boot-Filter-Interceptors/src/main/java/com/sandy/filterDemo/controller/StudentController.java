
package com.sandy.filterDemo.controller;

import com.sandy.filterDemo.dto.Student;
import com.sandy.filterDemo.dto.StudentResponseModfied;
import com.sandy.filterDemo.service.StudentService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // CREATE STUDENT
    @PostMapping
    public ResponseEntity<String> createStudent(
            @RequestBody Student student) {

        studentService.CreateStudent(student);

        return ResponseEntity.ok("Student Created");
    }

    // CREATE STUDENT WITH MODIFIED RESPONSE
    @PostMapping("/createModified")
    public ResponseEntity<StudentResponseModfied> createStudentModified(
            @RequestBody Student student) {

        StudentResponseModfied response =
                studentService.CreateStudentModified(student);

        return ResponseEntity.ok(response);
    }

    // GET ALL STUDENTS
    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents() {

        return ResponseEntity.ok(
                studentService.getAllStudents()
        );
    }

    // GET STUDENT BY ID
    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(
            @PathVariable int id) {

        return ResponseEntity.ok(
                studentService.getStudentById(id)
        );
    }

    // UPDATE STUDENT
    @PutMapping("/{id}")
    public ResponseEntity<Student> updateStudent(
            @PathVariable int id,
            @RequestBody Student student) {

        return ResponseEntity.ok(
                studentService.updateStudent(id, student)
        );
    }

    // DELETE STUDENT
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudent(
            @PathVariable int id) {

        studentService.deleteStudent(id);

        return ResponseEntity.ok("Student Deleted Successfully");
    }
}
