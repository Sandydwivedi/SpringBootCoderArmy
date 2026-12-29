
package com.Sandy.JDBC_demo_1.repository;

import com.Sandy.JDBC_demo_1.model.Student;
import org.springframework.stereotype.Repository;

import java.sql.*;

@Repository
public class StudentRepository {

    private final String url =
            "jdbc:mysql://localhost:3306/student_demo_jdbc";

    private final String username = "root";
    private final String password = "Sandy@2001!";

    // CREATE
    public void createStudent(Student student) {

        String sql = "INSERT INTO students(name, email, age) VALUES (?, ?, ?)";

        try (
                Connection connection =
                        DriverManager.getConnection(url, username, password);

                PreparedStatement ps = connection.prepareStatement(sql)
        ) {

            ps.setString(1, student.getName());
            ps.setString(2, student.getEmail());
            ps.setInt(3, student.getAge());

            int rowsAffected = ps.executeUpdate();

            if (rowsAffected == 1) {
                System.out.println("Student created successfully");
            } else {
                System.out.println("Student creation failed");
            }

        } catch (SQLException e) {
            System.out.println("Database operation failed");
            e.printStackTrace();
        }
    }

    // UPDATE
    public void updateStudent(long id, int age) {

        String sql = "UPDATE students SET age = ? WHERE id = ?";

        try (
                Connection connection =
                        DriverManager.getConnection(url, username, password);

                PreparedStatement ps = connection.prepareStatement(sql)
        ) {

            ps.setInt(1, age);
            ps.setLong(2, id);

            int rowsAffected = ps.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("Student updated successfully");
            } else {
                System.out.println("Student not found");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // DELETE
    public void deleteStudent(long id) {

        String sql = "DELETE FROM students WHERE id = ?";

        try (
                Connection connection =
                        DriverManager.getConnection(url, username, password);

                PreparedStatement ps = connection.prepareStatement(sql)
        ) {

            ps.setLong(1, id);

            int rowsAffected = ps.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("Student deleted successfully");
            } else {
                System.out.println("Student not found");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // READ BY ID
    public Student readStudentById(long id) {

        String sql =
                "SELECT id, name, email, age FROM students WHERE id = ?";

        try (
                Connection connection =
                        DriverManager.getConnection(url, username, password);

                PreparedStatement ps = connection.prepareStatement(sql)
        ) {

            ps.setLong(1, id);

            try (ResultSet resultSet = ps.executeQuery()) {

                if (resultSet.next()) {

                    Student student = mapRow(resultSet);

                    return student;
                }

                System.out.println("Student not found");
                return null;
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    // RESULTSET TO STUDENT OBJECT
    private Student mapRow(ResultSet resultSet) throws SQLException {

        Student student = new Student();

        student.setId(resultSet.getLong("id"));
        student.setName(resultSet.getString("name"));
        student.setEmail(resultSet.getString("email"));
        student.setAge(resultSet.getInt("age"));

        return student;
    }
}
