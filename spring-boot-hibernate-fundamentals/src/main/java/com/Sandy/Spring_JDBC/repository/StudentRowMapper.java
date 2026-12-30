package com.Sandy.Spring_JDBC.repository;

import com.Sandy.Spring_JDBC.model.Student;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class StudentRowMapper implements RowMapper<Student> {
    @Override
    public Student mapRow(ResultSet rs, int rowNum) throws SQLException {
        Student s = new Student();
        s.setAge(rs.getInt("age"));
        s.setEmail(rs.getString("email"));
        s.setName(rs.getString("name"));
        s.setId(rs.getLong("id"));

        return s;
    }
}
