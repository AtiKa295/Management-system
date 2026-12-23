package com.example.lms.mapper;

import com.example.lms.dto.CreateGroupRequest;
import com.example.lms.dto.GroupResponse;
import com.example.lms.dto.UpdateGroupRequest;
import com.example.lms.entity.Group;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface GroupMapper {
    Group toEntity(CreateGroupRequest request);
    GroupResponse toResponse(Group group);

    List<GroupResponse> toResponse(List<Group> groups);

    void updateGroup(UpdateGroupRequest request, @MappingTarget Group group);
}
