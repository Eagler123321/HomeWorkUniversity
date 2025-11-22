package com.example.homeworkuniversity.repository;

import com.example.homeworkuniversity.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {}