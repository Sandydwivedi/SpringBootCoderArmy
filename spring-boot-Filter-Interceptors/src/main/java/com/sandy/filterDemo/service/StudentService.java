
package com.sandy.filterDemo.service;

import com.sandy.filterDemo.dto.Student;
import com.sandy.filterDemo.dto.StudentResponseModfied;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentService {

    // Temporary in-memory storage. No database.
    private final List<Student> students = new ArrayList<>();

    public void CreateStudent(Student student) {
        students.add(student);

        System.out.println("Student Created");
        System.out.println(student.getAge());
        System.out.println(student.getName());
        System.out.println(student.getEmail());
    }

    public StudentResponseModfied CreateStudentModified(Student student) {

        students.add(student);

        StudentResponseModfied response =
                new StudentResponseModfied();

        response.setName(student.getName());
        response.setMessage("User saved Successfully");

        return response;
    }

    public List<Student> getAllStudents() {
        return students;
    }

    public Student getStudentById(int id) {
        if (id < 1 || id > students.size()) {
            throw new RuntimeException("Student not found");
        }

        return students.get(id - 1);
    }

    public Student updateStudent(int id, Student updatedStudent) {
        if (id < 1 || id > students.size()) {
            throw new RuntimeException("Student not found");
        }

        students.set(id - 1, updatedStudent);

        return updatedStudent;
    }

    public void deleteStudent(int id) {
        if (id < 1 || id > students.size()) {
            throw new RuntimeException("Student not found");
        }

        students.remove(id - 1);
    }
}
