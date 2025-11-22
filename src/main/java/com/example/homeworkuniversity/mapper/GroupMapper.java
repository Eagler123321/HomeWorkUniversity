package com.example.homeworkuniversity.mapper;

import com.example.homeworkuniversity.dto.GroupDto;
import com.example.homeworkuniversity.entity.Group;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.stereotype.Component;

import java.util.List;

@Mapper
@Component
public interface GroupMapper {
    @Mapping(target = "quantity", expression =
            "java(group.getStudentList() != null ? group.getStudentList().size() : 0)")
    GroupDto toDto(Group group);
    List<GroupDto> toDtoList(List<Group> groupList);
    @Mapping(target = "studentList", ignore = true)
    Group toEntity(GroupDto groupDto);
    List<Group> toEntityList(List<GroupDto> groupDtoList);
}
