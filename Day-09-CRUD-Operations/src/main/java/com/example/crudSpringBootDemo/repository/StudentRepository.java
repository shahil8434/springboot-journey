package com.example.crudSpringBootDemo.repository;


import com.example.crudSpringBootDemo.entity.Student;
import org.springframework.stereotype.Component;

@Component
public class StudentRepository {

    public Student saveStudent(Student studentReq){
        System.out.println("Inside StudentRepo");

        System.out.println("Exiting StudentRepo");

        Student s1 = new Student();
        s1.setName("Alok");
        s1.setAge(21);
        s1.setEmail("Alokjha@gmail.com");
        s1.setSubject("CSE");
        s1.setRollNo(9);

        return s1;
    }
}
