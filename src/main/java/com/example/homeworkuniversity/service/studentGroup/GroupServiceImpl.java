package com.example.homeworkuniversity.service.studentGroup;

import com.example.homeworkuniversity.dto.GroupDto;
import com.example.homeworkuniversity.entity.Group;
import com.example.homeworkuniversity.mapper.GroupMapper;
import com.example.homeworkuniversity.repository.GroupRepository;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

import static java.util.stream.Collectors.toList;

@Service
@Slf4j
public class GroupServiceImpl implements GroupService {
    private static final Logger logger
            = LoggerFactory.getLogger(GroupServiceImpl.class);

    private final GroupRepository groupRepository;
    private final GroupMapper groupMapper;

    public GroupServiceImpl(GroupRepository groupRepository, GroupMapper groupMapper) {
        this.groupRepository = groupRepository;
        this.groupMapper = groupMapper;
    }


    @Override
    public GroupDto createGroup(GroupDto groupDto) {
        logger.debug("Create group with data {} {}", groupDto, groupDto.getNumber());

        Group newGroup = groupMapper.toEntity(groupDto);

        return groupMapper.toDto(groupRepository.save(newGroup));
    }

    @Override
    public void deleteGroup(Long id) {
        logger.debug("Delete group by id {}", id);
        groupRepository.delete(groupRepository.getReferenceById(id));
    }

    @Override
    public GroupDto updateGroupById(GroupDto groupDto, Long id) {
        Group existingGroup = groupRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Group not found"));

        existingGroup.setNumber(groupDto.getNumber());

        return groupMapper.toDto(groupRepository.save(existingGroup));
    }

    @Override
    public List<GroupDto> getGroups() {
        logger.debug("Get all groups");
        List<Group> allGroups = groupRepository.findAll();

        return allGroups.stream()
                .map(groupMapper :: toDto)
                .collect(toList());
    }

    @Override
    public GroupDto getGroupById(Long id) {
        logger.debug("Get group by id {}", id);
        return groupMapper.toDto(groupRepository.getReferenceById(id));
    }
}
