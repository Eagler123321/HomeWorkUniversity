package com.example.homeworkuniversity.service.student;

import com.example.homeworkuniversity.dto.StudentDto;

import java.util.List;

public interface StudentService  {
    StudentDto createStudent(StudentDto studentDto);

    StudentDto updateStudentById(StudentDto studentDto, Long id);

    void deleteStudentById(Long id);

    List<StudentDto> getStudents();

    StudentDto getStudentById(Long id);
}

