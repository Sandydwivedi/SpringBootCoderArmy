package com.sandy.springbootCRUD.repository;

import com.sandy.springbootCRUD.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student,Long> {


    Optional<Student> findByIdAndIsDeletedFalse(Long id);

    List<Student> findAllByIsDeletedFalse();

    Boolean existsByEmail(String emailID);
}