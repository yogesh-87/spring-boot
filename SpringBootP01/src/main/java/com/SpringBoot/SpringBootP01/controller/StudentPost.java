package com.SpringBoot.SpringBootP01.controller;

import com.SpringBoot.SpringBootP01.dto.StudentRequest;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentPost {

    @PostMapping("/create")
    public String createStudent(@RequestBody StudentRequest request)
    {
        System.out.println("Student Created Successfully");
        return "Student created :"+request.getName();

    }

}
