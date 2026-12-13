package com.example.crudSpringBootDemo.controller;

import com.example.crudSpringBootDemo.entity.Student;
import com.example.crudSpringBootDemo.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private StudentService studentService;

    public StudentController(StudentService studentService){
        this.studentService = studentService;
    }

    //Create
    @PostMapping("create")
    public ResponseEntity<Student> createStudent(@RequestBody Student student){

        System.out.println("Inside Controller");

         Student createStudent = studentService.createStudent(student);

        System.out.println("Exiting Controller");
         return ResponseEntity.status(HttpStatus.CREATED).body(createStudent);
    }
    //Read

    //Update

    //Delete
}
