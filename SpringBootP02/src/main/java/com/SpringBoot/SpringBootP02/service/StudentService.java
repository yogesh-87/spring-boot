package com.SpringBoot.SpringBootP02.service;

import com.SpringBoot.SpringBootP02.entity.Student;
import com.SpringBoot.SpringBootP02.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    StudentRepository repository;

    public List<Student> getStudents(){
        return repository.findAll();
    }

    public Student findStudentById(Long id){
        return  repository.findById(id).orElseThrow(()->new RuntimeException("Student not found"));
    }

    public void deleteStudentById(long id){
         repository.deleteById(id);
    }
}
