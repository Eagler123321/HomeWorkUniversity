package com.example.homeworkuniversity.controller;

import com.example.homeworkuniversity.dto.GroupDto;
import com.example.homeworkuniversity.service.studentGroup.GroupService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/groups")
@Tag(name = "Group Controller", description  = "Operations with groups")
public class GroupController {
    @Autowired
    private GroupService groupService;

    @PostMapping
    @Operation(summary = "Creating group")
    public ResponseEntity<GroupDto> createGroup(@RequestBody GroupDto groupDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(groupService.createGroup(groupDto));
    }
    @PostMapping("/{id}")
    @Operation(summary = "Updating group")
    public GroupDto updateGroup(@RequestBody GroupDto groupDto, @PathVariable Long id){
        return groupService.updateGroupById(groupDto, id);
    }
    @DeleteMapping("/{id}")
    @Operation(summary = "Deleting group")
    public void deleteGroupById(@PathVariable("id") Long id){
        groupService.deleteGroup(id);
    }
    @GetMapping
    @Operation(summary = "Getting all groups")
    public List<GroupDto> getAllGroups(){
        return groupService.getGroups();
    }
    @GetMapping("/{id}")
    @Operation(summary = "Getting group by id")
    public GroupDto getGroupById(@PathVariable("id") Long id){return groupService.getGroupById(id);}
}
