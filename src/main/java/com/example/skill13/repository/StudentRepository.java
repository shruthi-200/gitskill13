package com.example.skill13.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.skill13.model.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {
}