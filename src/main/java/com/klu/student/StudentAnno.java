package com.klu.student;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class StudentAnno {

    private int studentId;
    private String name;
    private String course;
    private int year;

    // Constructor Injection
    public StudentAnno(
            @Value("102") int studentId,
            @Value("Ananya") String name,
            @Value("Spring Boot") String course,
            @Value("2") int year) {

        this.studentId = studentId;
        this.name = name;
        this.course = course;
        this.year = year;
    }

    // Setter Injection
    @Value("Advanced Spring")
    public void setCourse(String course) {
        this.course = course;
    }

    @Value("4")
    public void setYear(int year) {
        this.year = year;
    }

    public void display() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Name: " + name);
        System.out.println("Course: " + course);
        System.out.println("Year: " + year);
    }
}
