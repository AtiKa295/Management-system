package com.example.lms.service;

import com.example.lms.dto.CreateScheduleRequest;
import com.example.lms.dto.ScheduleResponse;
import com.example.lms.dto.UpdateScheduleRequest;
import com.example.lms.entity.Course;
import com.example.lms.entity.Group;
import com.example.lms.entity.Schedule;
import com.example.lms.entity.Teacher;
import com.example.lms.mapper.ScheduleMapper;
import com.example.lms.repository.CourseRepository;
import com.example.lms.repository.GroupRepository;
import com.example.lms.repository.ScheduleRepository;
import com.example.lms.repository.TeacherRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ScheduleService {
    private final ScheduleRepository scheduleRepository;
    private final GroupRepository groupRepository;
    private final TeacherRepository teacherRepository;
    private final CourseRepository courseRepository;
    private final ScheduleMapper scheduleMapper;

    public ScheduleService(
            ScheduleRepository scheduleRepository,
            GroupRepository groupRepository,
            TeacherRepository teacherRepository,
            CourseRepository courseRepository,
            ScheduleMapper scheduleMapper
    ) {
        this.scheduleRepository = scheduleRepository;
        this.groupRepository = groupRepository;
        this.teacherRepository = teacherRepository;
        this.courseRepository = courseRepository;
        this.scheduleMapper = scheduleMapper;
    }

    @Transactional
    public ScheduleResponse create(CreateScheduleRequest request) {
        checkTime(request.startTime(), request.endTime());

        Schedule schedule = scheduleMapper.toEntity(request);
        schedule.setStudyGroup(findGroup(request.groupId()));
        schedule.setTeacher(findTeacherOrNull(request.teacherId()));
        schedule.setCourse(findCourseOrNull(request.courseId()));

        return scheduleMapper.toResponse(scheduleRepository.save(schedule));
    }

    @Transactional(readOnly = true)
    public ScheduleResponse getById(Long id) {
        return scheduleMapper.toResponse(findSchedule(id));
    }

    @Transactional(readOnly = true)
    public List<ScheduleResponse> getAll() {
        return scheduleMapper.toResponses(scheduleRepository.findAll());
    }

    @Transactional
    public ScheduleResponse update(Long id, UpdateScheduleRequest request) {
        checkTime(request.startTime(), request.endTime());

        Schedule schedule = findSchedule(id);
        scheduleMapper.updateSchedule(request, schedule);
        schedule.setStudyGroup(findGroup(request.groupId()));
        schedule.setTeacher(findTeacherOrNull(request.teacherId()));
        schedule.setCourse(findCourseOrNull(request.courseId()));

        return scheduleMapper.toResponse(scheduleRepository.save(schedule));
    }

    @Transactional
    public void delete(Long id) {
        scheduleRepository.delete(findSchedule(id));
    }

    private Schedule findSchedule(Long id) {
        return scheduleRepository.findById(id).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Занятие не найдено")
        );
    }

    private Group findGroup(Long id) {
        return groupRepository.findById(id).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Группа не найдена")
        );
    }

    private Teacher findTeacherOrNull(Long id) {
        if (id == null) return null;
        return teacherRepository.findById(id).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Преподаватель не найден")
        );
    }

    private Course findCourseOrNull(Long id) {
        if (id == null) return null;
        return courseRepository.findById(id).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Курс не найден")
        );
    }

    private void checkTime(LocalDateTime start, LocalDateTime end) {
        if (start != null && end != null && !end.isAfter(start)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Конец занятия должен быть позже начала"
            );
        }
    }
}