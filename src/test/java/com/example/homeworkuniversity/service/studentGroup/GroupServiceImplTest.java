package com.example.homeworkuniversity.service.studentGroup;

import com.example.homeworkuniversity.dto.GroupDto;
import com.example.homeworkuniversity.entity.Group;
import com.example.homeworkuniversity.mapper.GroupMapper;
import com.example.homeworkuniversity.repository.GroupRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class GroupServiceImplTest {

    @InjectMocks
    private GroupServiceImpl groupServiceImpl;
    @Mock
    private GroupRepository groupRepository;
    @Mock
    private GroupMapper groupMapper;


    @Test
    public void GroupService_CreateGroup_ReturnsGroupDto(){
        Group group = Group.builder()
                .number(1)
                .build();
        GroupDto groupDto = GroupDto.builder()
                .number(1)
                .build();
        when(groupMapper.toEntity(groupDto)).thenReturn(group);
        when(groupRepository.save(any(Group.class))).thenReturn(group);
        when(groupMapper.toDto(group)).thenReturn(groupDto);

        GroupDto savedGroup = groupServiceImpl.createGroup(groupDto);

        assertThat(savedGroup).isNotNull();
        assertThat(savedGroup.getNumber()).isEqualTo(1);
    }
    @Test
    public void GroupService_DeleteGroup_ReturnsGroupDto(){
        Long groupId = 1L;
        Group group = Group.builder()
                .number(1)
                .build();

        when(groupRepository.getReferenceById(groupId)).thenReturn(group);

        groupServiceImpl.deleteGroup(groupId);

        verify(groupRepository).delete(group);
    }
    @Test
    public void GroupService_GetGroupById_ReturnsGroupDto() {
        Long groupId = 1L;
        Group group = Group.builder()
                .number(1)
                .build();
        GroupDto groupDto = GroupDto.builder()
                .number(1)
                .build();

        when(groupRepository.getReferenceById(groupId)).thenReturn(group);
        when(groupMapper.toDto(any(Group.class))).thenReturn(groupDto);

        GroupDto savedGroup = groupServiceImpl.getGroupById(groupId);

        assertThat(savedGroup).isNotNull();
        assertThat(savedGroup.getNumber()).isEqualTo(1);
    }
    @Test
    public void getGroups(){
        Group group1 = Group.builder().number(1).build();
        Group group2 = Group.builder().number(2).build();
        List<Group> groups = Arrays.asList(group1, group2);

        GroupDto groupDto1 = GroupDto.builder().number(1).build();
        GroupDto groupDto2 = GroupDto.builder().number(2).build();

        when(groupRepository.findAll()).thenReturn(groups);
        when(groupMapper.toDto(group1)).thenReturn(groupDto1);
        when(groupMapper.toDto(group2)).thenReturn(groupDto2);

        List<GroupDto> result = groupServiceImpl.getGroups();

        assertThat(result).isNotNull();
        assertThat(result).hasSize(2);
        assertThat(result).containsExactlyInAnyOrder(groupDto1, groupDto2);
    }
    @Test
    public void GroupService_UpdateGroup_ReturnsGroupDto(){
        Long groupId = 1L;
        Group group = Group.builder()
                .number(1)
                .build();
        GroupDto groupDto = GroupDto.builder()
                .number(1)
                .build();

        when(groupRepository.findById(groupId)).thenReturn(Optional.of(group));
        when(groupRepository.save(Mockito.any(Group.class))).thenReturn(group);
        when(groupMapper.toDto(any(Group.class))).thenReturn(groupDto);

        GroupDto savedGroup = groupServiceImpl.updateGroupById(groupDto, groupId);

        assertThat(savedGroup).isNotNull();
    }
}
