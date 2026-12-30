package com.Sandy.Spring_Hibernate_internals.repository;


import com.Sandy.Spring_Hibernate_internals.model.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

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

        Student s1 = entityManager.find(Student.class,id);

        Student s2 = entityManager.find(Student.class,id);


        System.out.println(s1==s2);
        return s2;
    }

    public void deleteStudent(Student student){
        entityManager.remove(student);
    }

    public void flush(){
        entityManager.flush();
    }

    public void detach(Student student){
        entityManager.detach(student);
    }

    public Student attachAgain(Student student){
        return entityManager.merge(student);
    }

    public void saveAll(List<Student> students){

        int counter = 0;

        for(Student s: students){
            counter ++;
            // 100 bachho ko persistent context me daalo phir usko flush karo aur context ko clear karo
            entityManager.persist(s);
            if(counter%100 ==0){
                entityManager.flush();
                entityManager.clear();
            }
        }
    }




}
