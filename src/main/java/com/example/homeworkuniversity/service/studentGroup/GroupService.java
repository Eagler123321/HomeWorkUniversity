package com.example.homeworkuniversity.service.studentGroup;

import com.example.homeworkuniversity.dto.GroupDto;

import java.util.List;

public interface GroupService {
    GroupDto createGroup(GroupDto GroupCreateDto);
    void deleteGroup(Long id);

    GroupDto updateGroupById(GroupDto groupDto, Long id);

    List<GroupDto> getGroups();

    GroupDto getGroupById(Long id);
}
