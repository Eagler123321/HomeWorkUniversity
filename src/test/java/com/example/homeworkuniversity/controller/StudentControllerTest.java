package com.example.homeworkuniversity.controller;


import com.example.homeworkuniversity.dto.StudentDto;
import com.example.homeworkuniversity.service.student.StudentServiceImpl;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.hamcrest.CoreMatchers;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentMatchers;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(controllers = StudentController.class)
@AutoConfigureMockMvc(addFilters = false)
@ExtendWith(MockitoExtension.class)
public class StudentControllerTest {
    @Autowired
    private MockMvc mockMvc;
    @MockitoBean
    private StudentServiceImpl studentServiceImpl;
    @Autowired
    private ObjectMapper objectMapper;

    private StudentDto studentDto;

    @BeforeEach
    public void init(){
        Long studentId = 1L;
        studentDto = StudentDto.builder().surname("Поспелов").studentGroupId(studentId).build();
    }
    @Test
    public void StudentController_CreateStudent_ReturnCreated() throws Exception{
        given(studentServiceImpl.createStudent(ArgumentMatchers.any()))
                .willAnswer(invocation -> invocation.getArgument(0));

        ResultActions response = mockMvc.perform(post("/students")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(studentDto)));

        response.andExpect(status().isCreated())
                .andExpect(jsonPath("$.surname", CoreMatchers.is(studentDto.getSurname())))
                .andExpect(jsonPath("$.studentGroupId").value(studentDto.getStudentGroupId()));
    }
    @Test
    public void StudentController_GetAllStudents_ReturnResponseDto() throws Exception{
        List<StudentDto> studentDtos = new ArrayList<>(Collections.singletonList(studentDto));

        when(studentServiceImpl.getStudents()).thenReturn(studentDtos);

        ResultActions response = mockMvc.perform(get("/students")
                .contentType(MediaType.APPLICATION_JSON));

        response
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.size()").value(1))
                .andExpect(jsonPath("$[0].surname").value(studentDto.getSurname()))
                .andExpect(jsonPath("$[0].studentGroupId").value(studentDto.getStudentGroupId()));
    }
    @Test
    public void StudentController_GetStudentById_ReturnReceivedStudent() throws Exception{
        Long studentId = 1L;
        when(studentServiceImpl.getStudentById(studentId)).thenReturn(studentDto);

        ResultActions response = mockMvc.perform(get("/students/{id}", studentId)
                .contentType(MediaType.APPLICATION_JSON));

        response.andExpect(status().isOk())
                .andExpect(jsonPath("$.surname", CoreMatchers.is(studentDto.getSurname())))
                .andExpect(jsonPath("$.studentGroupId").value(studentDto.getStudentGroupId()));
    }
    @Test
    public void StudentController_UpdateStudent_ReturnStudentDto() throws Exception {
        Long studentId = 1L;
        when(studentServiceImpl.updateStudentById(studentDto, studentId))
                .thenReturn(studentDto);

        ResultActions response = mockMvc.perform(post("/students/{id}", studentId)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(studentDto)));

        response.andExpect(status().isOk())
                .andExpect(jsonPath("$.surname", CoreMatchers.is(studentDto.getSurname())))
                .andExpect(jsonPath("$.studentGroupId").value(studentDto.getStudentGroupId()))
                .andDo(print());
    }
    @Test
    public void StudentController_DeleteStudent_ReturnString() throws Exception{
        Long studentId = 1L;
        doNothing().when(studentServiceImpl).deleteStudentById(studentId);

        ResultActions response = mockMvc.perform(delete("/students/{id}", studentId)
                .contentType(MediaType.APPLICATION_JSON));

        response.andExpect(status().isOk());
    }
}
