package com.example.lms.mapper;

import com.example.lms.dto.CreateScheduleRequest;
import com.example.lms.dto.ScheduleResponse;
import com.example.lms.dto.UpdateScheduleRequest;
import com.example.lms.entity.Schedule;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ScheduleMapper {
    @Mapping(target = "studyGroup", ignore = true)
    @Mapping(target = "teacher", ignore = true)
    @Mapping(target = "course", ignore = true)
    Schedule toEntity(CreateScheduleRequest request);

    @Mapping(target = "groupId", source = "studyGroup.id")
    @Mapping(target = "teacherId", source = "teacher.id")
    @Mapping(target = "courseId", source = "course.id")
    ScheduleResponse toResponse(Schedule schedule);

    List<ScheduleResponse> toResponses(List<Schedule> schedules);

    @Mapping(target = "studyGroup", ignore = true)
    @Mapping(target = "teacher", ignore = true)
    @Mapping(target = "course", ignore = true)
    void updateSchedule(UpdateScheduleRequest request, @MappingTarget Schedule schedule);
}