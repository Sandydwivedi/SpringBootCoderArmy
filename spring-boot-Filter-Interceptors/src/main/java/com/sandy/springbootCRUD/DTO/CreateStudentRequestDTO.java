package com.sandy.springbootCRUD.DTO;

import jakarta.validation.constraints.*;

public class CreateStudentRequestDTO {
    @NotBlank(message = "Name cannot be empty or blank")
    private String name;

    @Min(value = 18, message = "Minimum age should be 18")
    private int age;

    @Email
    private String email;

    @NotNull(message = "Roll Number cannot be empty")
    private Integer rollNo;

    @NotBlank(message = "Subject  cannot be empty")
    private String subject;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Integer getRollNo() {
        return rollNo;
    }

    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }
}
