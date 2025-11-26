package com.example.homeworkuniversity.service.studentGroup;

import com.example.homeworkuniversity.dto.GroupDto;
import com.example.homeworkuniversity.entity.Group;
import com.example.homeworkuniversity.mapper.GroupMapper;
import com.example.homeworkuniversity.repository.GroupRepository;
import org.junit.jupiter.api.BeforeEach;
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

    private final Long groupId = 1L;
    private final Long groupId2 = 2L;

    private final Integer number = 10;
    private final Integer number2 = 20;

    private Group group;
    private Group group2;

    private GroupDto groupDto;
    private GroupDto groupDto2;

    @BeforeEach
    public void init(){
        group = Group.builder().id(groupId).number(number).build();
        group2 = Group.builder().id(groupId2).number(number2).build();
        groupDto = GroupDto.builder().id(groupId).number(number).build();
        groupDto2 = GroupDto.builder().id(groupId2).number(number2).build();
    }
    @Test
    public void GroupService_CreateGroup_ReturnsGroupDto(){
        when(groupMapper.toEntity(groupDto)).thenReturn(group);
        when(groupRepository.save(any(Group.class))).thenReturn(group);
        when(groupMapper.toDto(group)).thenReturn(groupDto);

        GroupDto savedGroup = groupServiceImpl.createGroup(groupDto);

        assertThat(savedGroup).isNotNull();
        assertThat(savedGroup.getNumber()).isEqualTo(10);
    }
    @Test
    public void GroupService_DeleteGroup_ReturnsGroupDto(){
        when(groupRepository.getReferenceById(groupId)).thenReturn(group);

        groupServiceImpl.deleteGroup(groupId);

        verify(groupRepository).delete(group);
    }
    @Test
    public void GroupService_GetGroupById_ReturnsGroupDto() {
        when(groupRepository.getReferenceById(groupId)).thenReturn(group);
        when(groupMapper.toDto(any(Group.class))).thenReturn(groupDto);

        GroupDto savedGroup = groupServiceImpl.getGroupById(groupId);

        assertThat(savedGroup).isNotNull();
        assertThat(savedGroup.getNumber()).isEqualTo(10);
    }
    @Test
    public void getGroups(){
        List<Group> groups = Arrays.asList(group, group2);

        when(groupRepository.findAll()).thenReturn(groups);
        when(groupMapper.toDto(group)).thenReturn(groupDto);
        when(groupMapper.toDto(group2)).thenReturn(groupDto2);

        List<GroupDto> result = groupServiceImpl.getGroups();

        assertThat(result).isNotNull();
        assertThat(result).hasSize(2);
        assertThat(result).containsExactlyInAnyOrder(groupDto, groupDto2);
    }
    @Test
    public void GroupService_UpdateGroup_ReturnsGroupDto(){
        when(groupRepository.findById(groupId)).thenReturn(Optional.of(group));
        when(groupRepository.save(Mockito.any(Group.class))).thenReturn(group);
        when(groupMapper.toDto(any(Group.class))).thenReturn(groupDto);

        GroupDto savedGroup = groupServiceImpl.updateGroupById(groupDto, groupId);

        assertThat(savedGroup).isNotNull();
    }
}
