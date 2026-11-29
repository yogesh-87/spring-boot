package com.spring.StudentApi.service;


import com.spring.StudentApi.model.Student;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentService {

    private List<Student> student = new ArrayList<>();
    public StudentService(){
        student.add(new Student(1,"hera",68));
        student.add(new Student(2,"meraa",78));
    }

    public Student getStudentById(int id){
        for(Student st : student){
            if(st.getId() == id) {
                return st;
            }
        }
        return null;
    }

    public List<Student> getAllStudent(){
        return student;
    }
}
