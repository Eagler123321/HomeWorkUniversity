package com.example.homeworkuniversity.mapper;

import com.example.homeworkuniversity.dto.GroupDto;
import com.example.homeworkuniversity.dto.StudentDto;
import com.example.homeworkuniversity.entity.Group;
import com.example.homeworkuniversity.entity.Student;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.stereotype.Component;

import java.util.List;

@Mapper(uses = {GroupMapper.class})
@Component
public interface StudentMapper {
    @Mapping(target = "studentGroupId", source = "studentGroup.id")
    StudentDto toDto(Student student);
    List<StudentDto> toDtoList(List<Student> studentList);
    //target(id поле в entity), source(id поле в dto)
    @Mapping(target = "studentGroup", source = "studentGroupId")
    Student toEntity(StudentDto studentDto);
    List<Student> toEntityList(List<StudentDto> studentDtoList);

    default Group map(Long groupId) {
        if (groupId == null) {
            return null;
        }
        Group group = new Group();
        group.setId(groupId);
        return group;
    }

}
