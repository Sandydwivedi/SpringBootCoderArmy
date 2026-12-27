package com.sandy.springbootCRUD.controller;

import com.sandy.springbootCRUD.DTO.CreateStudentRequestDTO;
import com.sandy.springbootCRUD.DTO.CreateStudentResponseDTO;
import com.sandy.springbootCRUD.DTO.UpdateStudentRequestDTO;
import com.sandy.springbootCRUD.DTO.UpdateStudentResponseDTO;
import com.sandy.springbootCRUD.entity.Student;
import com.sandy.springbootCRUD.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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
    @PostMapping
    public ResponseEntity<CreateStudentResponseDTO> createStudent(
            @Valid @RequestBody CreateStudentRequestDTO createStudentRequestDTO){


        // now let suppose ye call krega service ki ek method ko createSTudent ko
        CreateStudentResponseDTO createdStudent =
                studentService.createStudent(createStudentRequestDTO);

        return ResponseEntity.
                status(HttpStatus.CREATED).
                body(createdStudent);

    }

    // get all Student ----> get ---> /api/student
    @GetMapping
    public ResponseEntity<List<CreateStudentResponseDTO>> getALLStudent(){

        List<CreateStudentResponseDTO> StudentList =
                studentService.getALLStudent();

        return ResponseEntity.ok(StudentList);

    }

    // get studentByID -----> get----> /api/student/{id}
    @GetMapping("/{id}")
    public ResponseEntity<CreateStudentResponseDTO> getStudent(
            @Valid  @PathVariable Long id){
        CreateStudentResponseDTO StudentResponse = studentService.getStudent(id);


        return ResponseEntity
                .ok(StudentResponse);

    }


    // Update Student ------> put ----> /api/student/{id}

    @PutMapping ("/{id}")
    public ResponseEntity<UpdateStudentResponseDTO> updateStudent(@PathVariable Long id
                                                 , @RequestBody UpdateStudentRequestDTO updateStudentRequestDTO

    ){
        UpdateStudentResponseDTO StudentResponse =
                studentService.updateStudent(id,updateStudentRequestDTO);


        return ResponseEntity
                .status(HttpStatus.OK)
                .body(StudentResponse);

    }


    // delete Student ---> delete ----> /api/studnet/{id}
    @DeleteMapping ("{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable Long id)

    {
      studentService.deleteStudent(id);

        return ResponseEntity.ok("Student Deleted successfully");

    }


    @PatchMapping ("/delete-soft/{id}")
    public ResponseEntity<String> deleteStudentSoflty(@PathVariable Long id)

    {
       studentService.deleteStudentSoftly(id);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body("Record Deleted");

    }

}
