package com.spring.StudentApi.controller;
import java.util.*;
import com.spring.StudentApi.model.Student;
import com.spring.StudentApi.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/student")
public class StudentController {


    private StudentService service;

//    public StudentController(StudentService service) {
//        this.service = service;
//    }

    @Autowired
    public void setService(StudentService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getStudentById(@PathVariable int id){
        Student st =  service.getStudentById(id);
        if(st == null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(st);
    }

    @GetMapping
    public List<Student> getAllStudent(){
        return service.getAllStudent();
    }

}
