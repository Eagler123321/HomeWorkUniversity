package com.example.homeworkuniversity.controller;

import com.example.homeworkuniversity.dto.StudentDto;
import com.example.homeworkuniversity.service.student.StudentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/students")
@Tag(name = "Student Controller", description = "Operations with students")
public class StudentController {
    @Autowired
    private StudentService studentService;

    @PostMapping
    @Operation(summary = "Creating student")
    public ResponseEntity<StudentDto> createStudent(@RequestBody StudentDto studentCreateDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(studentService.createStudent(studentCreateDto));
    }
    @PostMapping("/{id}")
    @Operation(summary = "Updating student")
    public ResponseEntity<StudentDto> updateStudentById(@RequestBody StudentDto studentCreateDto,
                                                        @PathVariable Long id){
        return ResponseEntity.status(HttpStatus.CREATED).body(studentService.updateStudentById(studentCreateDto, id));
    }
    @DeleteMapping("/{id}")
    @Operation(summary = "Deleting student")
    public void deleteStudentById(@PathVariable Long id) {
        studentService.deleteStudentById(id);
    }
    @GetMapping
    @Operation(summary = "Getting all students")
    public List<StudentDto> getAllStudents(){
        return studentService.getStudents();
    }
    @GetMapping("/{id}")
    @Operation(summary = "Getting student by id")
    public StudentDto getStudentById(@PathVariable("id") Long id){return studentService.getStudentById(id);}
}
