package com.Sandy.Spring_JDBC.repository;


import com.Sandy.Spring_JDBC.model.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.util.List;

@Repository
public class StudentRepository {


    @PersistenceContext
    private EntityManager entityManager;

    // create
    public void createStudent(Student student){
        entityManager.persist(student);
    }

    public Student findById(Long id){
       return entityManager.find(Student.class,id);
    }

    public void deleteStudent(Student student){
        entityManager.remove(student);
    }






}
