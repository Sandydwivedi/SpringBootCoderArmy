package com.Sandy.Spring_JDBC.repository;


import com.Sandy.Spring_JDBC.model.Student;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.util.List;

@Repository
public class StudentRepository {

    // jdbc internally calls with datasource
    private final JdbcTemplate jdbcTemplate;

    public StudentRepository(JdbcTemplate jdbcTemplate){
        this.jdbcTemplate = jdbcTemplate;
    }

    public void createStudent(Student student){

        String sql = """
                INSERT INTO students(name, email , age)
                VALUES (?,?,?)
                """;

        int rowAffected = jdbcTemplate.update(sql,
                student.getName(),student.getEmail(),student.getAge());

        if(rowAffected==1){
            System.out.println("Student created successfully");
        }
        else {
            System.out.println("Create student Failed");
        }
    }



    public void updateStudent(Student student, Long id){

        String sql = """
                UPDATE students
                SET Name = ? , email = ?, age = ?
                WHERE id = ?
                """;

        int rowAffected = jdbcTemplate.update(sql,
                student.getName(),student.getEmail(),student.getAge(),id);


        if(rowAffected == 1){
            System.out.println("Student Updated successfully");
        }

        else {
            System.out.println("Update Student failed");
        }
    }


    public void deleteStudent(Long id) {

        String sql = """
            DELETE FROM students
            WHERE id = ?
            """;

        int rowAffected = jdbcTemplate.update(sql, id);

        if (rowAffected == 1) {
            System.out.println("Student deleted successfully");
        } else {
            System.out.println("Student not found");
        }
    }


    public List<Student> getStudents(){
        String sql = """
                 SELECT id, name, email , age FROM students
                """;

         List<Student> studentList = jdbcTemplate.query(sql, new StudentRowMapper());

         return studentList;


    }

    public Student getStudentById(Long id){
        String sql = """
                 SELECT id, email , name , age FROM students
                 WHERE id = ?
                """;

       return jdbcTemplate.queryForObject(sql, new StudentRowMapper(),id);


    }

}
