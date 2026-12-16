package com.example.Sachin.controller;

import com.example.Sachin.model.Student;

import com.example.Sachin.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController

@RequestMapping("/api/students")
public class StudentController {
    private StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // CRUD 1 CREATE
    @PostMapping("/create")
    public ResponseEntity<Student> createStudent(@RequestBody Student student) {
        System.out.println("inside StudentController");
        Student createStudent = studentService.createStudent(student);
        System.out.println("Existing Controller");
        return ResponseEntity.status(HttpStatus.CREATED).body(createStudent);
    }
// GetMaping one
    @GetMapping("/get/{id}") // For one Id
    public ResponseEntity<Student>getStudent(@PathVariable Long id){
        Student studentRes=  studentService.getStudent(id);
        // return   ResponseEntity.status(HttpStatus.OK).body(studentRes); or
        return  ResponseEntity.ok(studentRes);

    }

    // GetMapping All
@GetMapping("/getAll")
    public ResponseEntity<List<Student>>getAllStudent(){
     List< Student> studentList=  studentService.getAllStudent();
      if(studentList.isEmpty()){
          return   ResponseEntity.notFound().build();
      }
     // return   ResponseEntity.status(HttpStatus.OK).body(studentRes); or
      return  ResponseEntity.ok(studentList);

    }
// Put Mapping
    @PutMapping("/update/{id}") // For one Id
    public ResponseEntity<Student>updateStudent(@PathVariable Long id,@RequestBody Student studentReq){
        Student studentRes=  studentService.updateStudent(id, studentReq);
        if(studentRes==null){
            return ResponseEntity.notFound().build();
        }
        // return   ResponseEntity.status(HttpStatus.OK).body(studentRes); or
        return  ResponseEntity.ok(studentRes);

    }

    // Delete
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable Long id){
        Boolean isDeleted = studentService.deleteStudent(id);
        if(!isDeleted){
            return  ResponseEntity.notFound().build();
        }
        return  ResponseEntity.ok(" Record Deleted");

    }
}



