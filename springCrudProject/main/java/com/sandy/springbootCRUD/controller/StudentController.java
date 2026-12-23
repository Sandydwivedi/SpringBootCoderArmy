package com.sandy.springbootCRUD.controller;

import com.sandy.springbootCRUD.entity.Student;
import com.sandy.springbootCRUD.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {


    // controller uses service layer isliye uska ek object hona chahiye yaha
    private StudentService studentService;

    public StudentController (StudentService studentService){
        this.studentService = studentService;
    }



    // CRUD operation

    // create Student  ----> post ---> /api/student

    // @RequestBody HTTP request ki body mein aaye JSON ko Java object mein badal deta hai. Ye kaam Spring Jackson library se karwata hai.
    @PostMapping("/create")
    public ResponseEntity<Student> createStudent(@RequestBody Student student){
        System.out.println(student.getName());
        System.out.println(student.getAge());

        // now let suppose ye call krega service ki ek method ko createSTudent ko
        Student createdStudent = studentService.createStudent(student);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdStudent);

    }

    // get all Student ----> get ---> /api/student
    @GetMapping("/getAll")
    public ResponseEntity<List<Student>> getALLStudent(){
        List<Student> StudentList = studentService.getALLStudent();

        if(StudentList.isEmpty()){
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(null);
        }
        return ResponseEntity.ok(StudentList);


    }

    // get studentByID -----> get----> /api/student/{id}
    @GetMapping("/get/{id}")
    public ResponseEntity<Student> getStudent(@PathVariable Long id){
        Student StudentResponse = studentService.getStudent(id);

        if(StudentResponse==null){
            return ResponseEntity
                    .notFound().build();
        }
        return ResponseEntity
                .ok(StudentResponse);

    }


    // Update Student ------> put ----> /api/student/{id}

    @PutMapping ("/updateStudent/{id}")
    public ResponseEntity<Student> updateStudent(@PathVariable Long id
                                                 ,@RequestBody Student studentreq

    ){
        Student StudentResponse = studentService.updateStudent(id,studentreq);

        if(StudentResponse==null){
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(null);
        }
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(StudentResponse);

    }


    // delete Student ---> delete ----> /api/studnet/{id}
    @DeleteMapping ("/deleteStudent/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable Long id)

    {
        Boolean isDeleted = studentService.deleteStudent(id);

        if(!isDeleted){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity
                .status(HttpStatus.OK)
                .body("Record Deleted");

    }


    @PatchMapping ("/delete-soft/{id}")
    public ResponseEntity<String> deleteStudentSoflty(@PathVariable Long id)

    {
        Boolean isDeleted = studentService.deleteStudentSoftly(id);

        if(!isDeleted){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity
                .status(HttpStatus.OK)
                .body("Record Deleted");

    }

}
