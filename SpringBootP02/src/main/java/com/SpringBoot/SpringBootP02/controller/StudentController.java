package com.SpringBoot.SpringBootP02.controller;

import com.SpringBoot.SpringBootP02.entity.Student;
import com.SpringBoot.SpringBootP02.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {
    @Autowired
    StudentService service;

    @GetMapping("/all")
    public List<Student> findAll(){
        return service.getStudents();
    }

    @GetMapping("/{id}")
    public Student findStudent(@PathVariable Long id){
        return service.findStudentById(id);
    }

    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable Long id){
        service.deleteStudentById(id);
        return "Delete Successfully";
    }
}
