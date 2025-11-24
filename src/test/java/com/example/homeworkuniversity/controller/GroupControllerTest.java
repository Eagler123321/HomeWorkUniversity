package com.example.homeworkuniversity.controller;

import com.example.homeworkuniversity.dto.GroupDto;
import com.example.homeworkuniversity.entity.Group;
import com.example.homeworkuniversity.service.studentGroup.GroupServiceImpl;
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
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(controllers = GroupController.class)
@AutoConfigureMockMvc(addFilters = false)
@ExtendWith(MockitoExtension.class)
public class GroupControllerTest {
    @Autowired
    private MockMvc mockMvc;
    @MockitoBean
    private GroupServiceImpl groupServiceImpl;
    @Autowired
    private ObjectMapper objectMapper;

    private Group group;
    private GroupDto groupDto;

    @BeforeEach
    public void init(){
        group = Group.builder().number(3).build();
        groupDto = GroupDto.builder().number(2).build();
    }

    @Test
    public void GroupController_CreateGroup_ReturnCreated() throws Exception{
        given(groupServiceImpl.createGroup(ArgumentMatchers.any()))
                .willAnswer(invocation -> invocation.getArgument(0));

        ResultActions response = mockMvc.perform(post("/groups")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(groupDto)));

        response.andExpect(status().isCreated())
                .andExpect(jsonPath("$.number", CoreMatchers.is(groupDto.getNumber())));
    }
    @Test
    public void GroupController_GetAllGroups_ReturnResponseDto() throws Exception{
        List<GroupDto> groupDtos = new ArrayList<>(Collections.singletonList(groupDto));
        
        when(groupServiceImpl.getGroups()).thenReturn(groupDtos);

        ResultActions response = mockMvc.perform(get("/groups")
                .contentType(MediaType.APPLICATION_JSON));

        response
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.size()").value(1))
                .andExpect(jsonPath("$[0].number").value(groupDto.getNumber()));
    }
    @Test
    public void GroupController_GetGroupById_ReturnReceivedGroup() throws Exception{
        Long groupId = 1L;
        when(groupServiceImpl.getGroupById(groupId)).thenReturn(groupDto);

        ResultActions response = mockMvc.perform(get("/groups/{id}", groupId)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(groupDto)));

        response.andExpect(status().isOk())
                .andExpect(jsonPath("$.number", CoreMatchers.is(groupDto.getNumber())));
    }
    @Test
    public void GroupController_UpdateGroup_ReturnGroupDto() throws Exception {
        Long groupId = 1L;
        when(groupServiceImpl.updateGroupById(groupDto, groupId))
                .thenReturn(groupDto);

        ResultActions response = mockMvc.perform(post("/groups/{id}", groupId)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(groupDto)));

        response.andExpect(status().isOk())
                .andExpect(jsonPath("$.number", CoreMatchers.is(groupDto.getNumber())));
    }
    @Test
    public void GroupController_DeleteGroup_ReturnString() throws Exception{
        Long groupId = 1L;
        doNothing().when(groupServiceImpl).deleteGroup(groupId);

        ResultActions response = mockMvc.perform(delete("/groups/{id}", groupId)
                .contentType(MediaType.APPLICATION_JSON));

        response.andExpect(status().isOk());
    }
}
