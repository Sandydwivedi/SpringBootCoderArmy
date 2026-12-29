package com.Sandy.JDBC_demo_1;

import com.Sandy.JDBC_demo_1.model.Student;
import com.Sandy.JDBC_demo_1.repository.StudentRepository;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})
public class JdbcDemo1Application {

	public static void main(String[] args) throws SQLException {

		SpringApplication.run(JdbcDemo1Application.class, args);
		System.out.println("Hello World");

		StudentRepository studentRepository = new StudentRepository();
		studentRepository.createStudent(new Student("Sachin","sachin@gmail.com",23));
		// studentRepository.updateStudent();
		//studentRepository.deleteStudent();

		//studentRepository.readStudentById();







	}

}
