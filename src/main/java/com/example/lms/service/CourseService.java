package com.example.lms.service;

import com.example.lms.dto.CourseResponse;
import com.example.lms.dto.CreateCourseRequest;
import com.example.lms.dto.UpdateCourseRequest;
import com.example.lms.entity.Course;
import com.example.lms.entity.Teacher;
import com.example.lms.mapper.CourseMapper;
import com.example.lms.repository.CourseRepository;
import com.example.lms.repository.TeacherRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class CourseService {
    private final CourseRepository courseRepository;
    private final TeacherRepository teacherRepository;
    private final CourseMapper courseMapper;

    public CourseService(
            CourseRepository courseRepository,
            TeacherRepository teacherRepository,
            CourseMapper courseMapper
    ) {
        this.courseRepository = courseRepository;
        this.teacherRepository = teacherRepository;
        this.courseMapper = courseMapper;
    }

    @Transactional
    public CourseResponse create(CreateCourseRequest request) {
        Teacher teacher = findTeacher(request.teacherId());
        Course course = courseMapper.toEntity(request);
        course.setTeacher(teacher);

        Course savedCourse = courseRepository.save(course);
        return courseMapper.toResponse(savedCourse);
    }

    @Transactional(readOnly = true)
    public CourseResponse getById(Long id) {
        return courseMapper.toResponse(findCourse(id));
    }

    @Transactional(readOnly = true)
    public List<CourseResponse> getAll() {
        return courseMapper.toResponses(courseRepository.findAll());
    }

    @Transactional
    public CourseResponse update(Long id, UpdateCourseRequest request) {
        Course course = findCourse(id);
        Teacher teacher = findTeacher(request.teacherId());

        courseMapper.updateCourse(request, course);
        course.setTeacher(teacher);

        Course savedCourse = courseRepository.save(course);
        return courseMapper.toResponse(savedCourse);
    }

    @Transactional
    public void delete(Long id) {
        courseRepository.delete(findCourse(id));
    }

    private Course findCourse(Long id) {
        return courseRepository.findById(id).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Курс не найден")
        );
    }

    private Teacher findTeacher(Long id) {
        return teacherRepository.findById(id).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Преподаватель не найден")
        );
    }
}