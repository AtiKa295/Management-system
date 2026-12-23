package com.example.lms.controller;


import com.example.lms.dto.CreateGroupRequest;
import com.example.lms.dto.GroupResponse;
import com.example.lms.dto.UpdateGroupRequest;
import com.example.lms.service.GroupService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/groups")
public class GroupController {
    private final GroupService groupService;

    public GroupController(GroupService groupService) {
        this.groupService = groupService;
    }

    @PostMapping
    public GroupResponse create(@Valid @RequestBody CreateGroupRequest request) {
        return groupService.create(request);
    }

    @GetMapping("/{id}")
    public GroupResponse getById(@PathVariable Long id) {
        return groupService.getById(id);
    }

    @GetMapping
    public List<GroupResponse> getAll() {
        return groupService.getAll();
    }

    @PutMapping("/{id}")
    public GroupResponse update(
            @PathVariable Long id,
            @Valid @RequestBody UpdateGroupRequest request
    ) {
        return groupService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        groupService.delete(id);
    }
}
