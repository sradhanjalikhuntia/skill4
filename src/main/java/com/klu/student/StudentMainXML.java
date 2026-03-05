package com.klu.student;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class StudentMainXML {

    public static void main(String[] args) {

        // Step 1: Load Spring IoC Container
        ApplicationContext context =
                new ClassPathXmlApplicationContext("beans.xml");

        // Step 2: Get the Student bean
        Student student = (Student) context.getBean("student");

        // Step 3: Call method
        student.display();
    }
}
