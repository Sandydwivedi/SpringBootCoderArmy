package com.Sandy.Spring_JDBC.model;


import jakarta.persistence.*;
import org.springframework.context.annotation.Primary;

import java.util.Set;

@Entity
@Table(name="Students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "student_name",nullable = false,length = 100)
    private String name;

    @Column(unique = true,nullable = false,insertable = true,updatable = true)
    private String email;
    private int age;

    @Convert(converter = BooleanToStringConvertor.class)
    private Boolean isMonitor;


    @Embedded
    private Address address;

    @Transient
    public Boolean getMonitor() {
        return isMonitor;
    }

    public void setMonitor(Boolean monitor) {
        isMonitor = monitor;
    }


    // stroring collection framework

    @ElementCollection
    @CollectionTable(
            name="Student_skills",
            joinColumns = @JoinColumn(name = "student_id")
    )
    @Column(name = "Skills")
    private Set<String> skills;

//    public String getAddress() {
//        return address;
//    }
//
//    public void setAddress(String address) {
//        this.address = address;
//    }

    // No-args constructor
    public Student() {
    }

    // Parameterized constructor


    public Student(Long id, String name, String email, int age, Boolean isMonitor, Address address, Set<String> skills) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.age = age;
        this.isMonitor = isMonitor;
        this.address = address;
        this.skills = skills;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    public Set<String> getSkills() {
        return skills;
    }

    public void setSkills(Set<String> skills) {
        this.skills = skills;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", age=" + age +
                '}';
    }
}
