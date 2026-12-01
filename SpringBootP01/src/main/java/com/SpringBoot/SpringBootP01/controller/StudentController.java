package com.SpringBoot.SpringBootP01.controller;

import com.SpringBoot.SpringBootP01.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {


//     @GetMapping("/student/{id}")
//     public String getStudentById(@PathVariable int id)
//     {
//         return "Student id is "+id;
//     }

//    @GetMapping("/student/search")
//    public String searchStudent(@RequestParam String course)
//    {
//        return "Search students for course: "+course;
//    }


    @GetMapping("/student/{id}")
    public ResponseEntity<String> getStudent(@PathVariable int id) {
        if (id <= 0) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("Invalid student id");
        }

        return ResponseEntity.ok("Student found");
    }
}
