package com.example.lms.service;

import com.example.lms.dto.CreateGroupRequest;
import com.example.lms.dto.GroupResponse;
import com.example.lms.dto.UpdateGroupRequest;
import com.example.lms.entity.Group;
import com.example.lms.mapper.GroupMapper;
import com.example.lms.repository.GroupRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class GroupService {
    private final GroupRepository groupRepository;
    private final GroupMapper groupMapper;

    public GroupService(GroupRepository groupRepository, GroupMapper groupMapper) {
        this.groupRepository = groupRepository;
        this.groupMapper = groupMapper;
    }


    public GroupResponse create(CreateGroupRequest request) {
        Group group = groupMapper.toEntity(request);
        Group savedGroup = groupRepository.save(group);
        return groupMapper.toResponse(savedGroup);
    }

    public GroupResponse getById(Long id) {
        Group group = groupRepository.findById(id).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Группа не найдена")
        );

        return groupMapper.toResponse(group);
    }

    public List<GroupResponse> getAll() {
        List<Group> groups = groupRepository.findAll();
        return groupMapper.toResponse(groups);
    }

    public GroupResponse update(Long id, UpdateGroupRequest request) {
        Group group = groupRepository.findById(id).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Группа не найдена")
        );
        groupMapper.updateGroup(request, group);
        Group savedGroup = groupRepository.save(group);
        return groupMapper.toResponse(savedGroup);
    }

    public void delete(Long id) {
        Group group = groupRepository.findById(id).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Группа не найдена")
        );
        groupRepository.delete(group);
    }


}
