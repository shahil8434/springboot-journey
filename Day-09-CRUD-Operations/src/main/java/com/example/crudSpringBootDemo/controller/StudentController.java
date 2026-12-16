package com.example.crudSpringBootDemo.controller;

import com.example.crudSpringBootDemo.entity.Student;
import com.example.crudSpringBootDemo.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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

         Student createStudent = studentService.createStudent(student);

         return ResponseEntity.status(HttpStatus.CREATED).body(createStudent);
    }


    //GET
    @GetMapping("/get/{id}")
    public ResponseEntity<Student> getStudent(@PathVariable Long id){

            Student studentResp = studentService.getStudent(id);

            if(studentResp == null){
                return ResponseEntity.notFound().build();
            }

            return ResponseEntity.status(HttpStatus.OK).body(studentResp);

    }

    //GETALL
    @GetMapping("/getAll")
    public ResponseEntity<List<Student>> getAllStudent(){

        List<Student> studentsList = studentService.getAllStudent();

        if(studentsList.isEmpty()){
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.status(HttpStatus.OK).body(studentsList);

    }
    //Update

    @PutMapping("/update/{id}")
    public ResponseEntity<Student> updateStudent(@PathVariable Long id, @RequestBody Student studentReq){

        Student studentResp = studentService.updateStudent(id, studentReq);

        if(studentResp == null){
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.status(HttpStatus.OK).body(studentResp);

    }

    //Delete

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable Long id){
            Boolean    isDeleted = studentService.deleteStudent(id);

            if (!isDeleted){
                return ResponseEntity.notFound().build();
            }

            return ResponseEntity.ok("Record Deleted");
    }

    //Soft Delete

    @PatchMapping("/delete-soft/{id}")
    public ResponseEntity<String> deleteStudentSoftly(@PathVariable Long id) {

        Boolean isDeleted = studentService.deleteStudentSoftly(id);

        if (!isDeleted) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok("Record Deleted");
    }
}
