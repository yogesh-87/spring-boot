package com.SpringBoot.SpringBootP02.repository;

import com.SpringBoot.SpringBootP02.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student,Long> {
}
