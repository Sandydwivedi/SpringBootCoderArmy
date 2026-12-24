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
    @PostMapping("/create")
    public ResponseEntity<CreateStudentResponseDTO> createStudent(
            @Valid @RequestBody CreateStudentRequestDTO createStudentRequestDTO){


        // now let suppose ye call krega service ki ek method ko createSTudent ko
        CreateStudentResponseDTO createdStudent = studentService.createStudent(createStudentRequestDTO);
        return ResponseEntity.
                status(HttpStatus.CREATED).
                body(createdStudent);

    }

    // get all Student ----> get ---> /api/student
    @GetMapping("/getAll")
    public ResponseEntity<List<CreateStudentResponseDTO>> getALLStudent(){
        List<CreateStudentResponseDTO> StudentList = studentService.getALLStudent();

        if(StudentList.isEmpty()){
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(null);
        }
        return ResponseEntity.ok(StudentList);


    }

    // get studentByID -----> get----> /api/student/{id}
    @GetMapping("/get/{id}")
    public ResponseEntity<CreateStudentResponseDTO> getStudent( @Valid  @PathVariable Long id){
        CreateStudentResponseDTO StudentResponse = studentService.getStudent(id);

        if(StudentResponse==null){
            return ResponseEntity
                    .notFound().build();
        }
        return ResponseEntity
                .ok(StudentResponse);

    }


    // Update Student ------> put ----> /api/student/{id}

    @PutMapping ("/updateStudent/{id}")
    public ResponseEntity<UpdateStudentResponseDTO> updateStudent(@PathVariable Long id
                                                 , @RequestBody UpdateStudentRequestDTO updateStudentRequestDTO

    ){
        UpdateStudentResponseDTO StudentResponse =
                studentService.updateStudent(id,updateStudentRequestDTO);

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
