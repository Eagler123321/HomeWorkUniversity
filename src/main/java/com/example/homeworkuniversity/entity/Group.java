package com.example.homeworkuniversity.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Table(name = "student_group")
@Data
public class Group {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(length = 10)
    private Integer number;
    @OneToMany(mappedBy = "studentGroup")
    private List<Student> studentList;

}
