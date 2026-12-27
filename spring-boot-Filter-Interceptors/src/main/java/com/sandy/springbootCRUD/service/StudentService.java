package com.sandy.springbootCRUD.service;

import com.sandy.springbootCRUD.DTO.CreateStudentRequestDTO;
import com.sandy.springbootCRUD.DTO.CreateStudentResponseDTO;
import com.sandy.springbootCRUD.DTO.UpdateStudentRequestDTO;
import com.sandy.springbootCRUD.DTO.UpdateStudentResponseDTO;
import com.sandy.springbootCRUD.entity.Student;
import com.sandy.springbootCRUD.exception.DuplicateResourceException;
import com.sandy.springbootCRUD.exception.ResourceNotFoundException;
import com.sandy.springbootCRUD.repository.StudentRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

   private StudentRepository studentRepository;

   public StudentService(StudentRepository studentRepository){
       this.studentRepository = studentRepository;
   }


    public CreateStudentResponseDTO createStudent(CreateStudentRequestDTO createStudentRequestDTO){
          System.out.println("Inside service");
        // businness logic

        // we need to convert the Request DTO to entity before passing to repository
        // beacuse entity save hota hai db me na ki requestDto


        Student student = mapToEntity(createStudentRequestDTO);

        if(emailExist(student)){
            throw  new DuplicateResourceException("Student with email "+ student.getEmail() +" Already Exist");
        }


        student.setCreatedAt(LocalDateTime.now());
        student.setUpdatedAt(LocalDateTime.now());

        Student studentResp = studentRepository.save(student);
        CreateStudentResponseDTO createStudentResponseDTO = mapToDTO(studentResp);
        return createStudentResponseDTO;

//        student.setDeleted(false);

        // store to db
        //studentReq.setDeleted(false);

        // convert again entity to response DTO

    }



    public CreateStudentResponseDTO getStudent(Long id){

//       // findByIdAndDeletedFalse
//        Optional<Student> existingStudent  = studentRepository.findByIdAndIsDeletedFalse(id);
//
////        if(existingStudent.isEmpty()){
////            return null;
////        }
//
//        // entity  ----> DTO
//
//        CreateStudentResponseDTO studentToReturn = mapToDTO(existingStudent.get());
//        studentToReturn.setMessage("Here is your User");
//        return studentToReturn;


        // to handle my null and all excpetion i will use this
        Student student = studentRepository.
                findByIdAndIsDeletedFalse(id)
                .orElseThrow(()-> new ResourceNotFoundException("Student with "+ id + " Not found"));

        return mapToDTO(student);

    }


    public List<CreateStudentResponseDTO> getALLStudent(){

        List<Student> studentList = studentRepository.findAllByIsDeletedFalse();


        return studentList.stream()
                .map(student -> {
                    CreateStudentResponseDTO dto = mapToDTO(student);
                    dto.setMessage("Student Fetched Successfully");
                    return dto;
                })
                .toList();


    }

    public UpdateStudentResponseDTO updateStudent(Long id , UpdateStudentRequestDTO studentreq){
        Student existingStudent =
                studentRepository.
                        findByIdAndIsDeletedFalse(id)
                        .orElseThrow(()-> new ResourceNotFoundException("Student with "+ id + " Not found"));



        existingStudent.setName(studentreq.getName());
        existingStudent.setSubject(studentreq.getSubject());
        existingStudent.setRollNo(studentreq.getRollNo());
        existingStudent.setAge(studentreq.getAge());
        existingStudent.setUpdatedAt(LocalDateTime.now());

       Student savedStudent =  studentRepository.save(existingStudent);
       return mapToUpdateDTO(savedStudent);


    }

    public  void deleteStudent(Long id){
        Student studentToDelete = studentRepository
                .findByIdAndIsDeletedFalse(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Student with " + id + " Not found"));

        studentRepository.delete(studentToDelete);


    }

    public  void deleteStudentSoftly(Long id){

       // get
        // isDeleted = 1;
        // save kar dunga

        Student existingStudent = studentRepository.
                findByIdAndIsDeletedFalse(id).
                orElseThrow(()->new ResourceNotFoundException("Student with "+ id + " Not found"));



        existingStudent.setDeleted(true);

        studentRepository.save(existingStudent);


    }



    private Student mapToEntity(CreateStudentRequestDTO createStudentRequestDTO){
       Student s1 = new Student();
       s1.setName(createStudentRequestDTO.getName());
       s1.setAge(createStudentRequestDTO.getAge());
       s1.setEmail(createStudentRequestDTO.getEmail());
       s1.setRollNo(createStudentRequestDTO.getRollNo());
       s1.setSubject(createStudentRequestDTO.getSubject());
       s1.setDeleted(false);
       return s1;

    }

    private CreateStudentResponseDTO mapToDTO(Student student){
       CreateStudentResponseDTO createStudentResponseDTO = new CreateStudentResponseDTO();
       createStudentResponseDTO.setId(student.getId());
       createStudentResponseDTO.setName(student.getName());
       createStudentResponseDTO.setAge(student.getAge());
       createStudentResponseDTO.setEmail(student.getEmail());
       createStudentResponseDTO.setRollNo(student.getRollNo());
       createStudentResponseDTO.setSubject(student.getSubject());
       createStudentResponseDTO.setMessage("Student Saved Successfully");
       createStudentResponseDTO.setCreatedAt(student.getCreatedAt());
       createStudentResponseDTO.setUpdatedAt(student.getUpdatedAt());

       return createStudentResponseDTO;

    }

    private UpdateStudentResponseDTO mapToUpdateDTO(Student student){
        UpdateStudentResponseDTO updateStudentResponseDTO = new UpdateStudentResponseDTO();
        updateStudentResponseDTO.setId(student.getId());
        updateStudentResponseDTO.setName(student.getName());
        updateStudentResponseDTO.setAge(student.getAge());
        updateStudentResponseDTO.setEmail(student.getEmail());
        updateStudentResponseDTO.setRollNo(student.getRollNo());
        updateStudentResponseDTO.setSubject(student.getSubject());
        updateStudentResponseDTO.setMessage("Student Updated Successfully");
        updateStudentResponseDTO.setUpdatedAt(student.getUpdatedAt());

        return updateStudentResponseDTO;

    }


    private Boolean emailExist(Student student){
      return studentRepository.existsByEmail(student.getEmail());
    }
}
