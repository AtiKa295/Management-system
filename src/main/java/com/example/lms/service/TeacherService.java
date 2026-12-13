package com.example.lms.service;

import com.example.lms.dto.CreateTeacherRequest;
import com.example.lms.dto.TeacherResponse;
import com.example.lms.dto.UpdateTeacherRequest;
import com.example.lms.entity.Teacher;
import com.example.lms.mapper.TeacherMapper;
import com.example.lms.repository.TeacherRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TeacherService {
    private final TeacherRepository teacherRepository;
    private final TeacherMapper teacherMapper;

    public TeacherService(TeacherRepository teacherRepository, TeacherMapper teacherMapper) {
        this.teacherRepository = teacherRepository;
        this.teacherMapper = teacherMapper;
    }

    public TeacherResponse create(CreateTeacherRequest request) {
        Teacher teacher = teacherMapper.toEntity(request);

        Teacher savedTeacher = teacherRepository.save(teacher);

        return teacherMapper.toResponse(savedTeacher);
    }

    public TeacherResponse getById(Long id) {
        Optional<Teacher> foundTeacher = teacherRepository.findById(id);

        Teacher teacher = foundTeacher.orElseThrow();

        return teacherMapper.toResponse(teacher);
    }

    public List<TeacherResponse> getAll() {
        List<Teacher> teachers = teacherRepository.findAll();
        return teacherMapper.toResponses(teachers);
    }

    public TeacherResponse update(Long id, UpdateTeacherRequest request) {
        Teacher teacher = teacherRepository.findById(id).orElseThrow();
        teacherMapper.updateTeacher(request, teacher);
        Teacher savedTeacher = teacherRepository.save(teacher);
        return teacherMapper.toResponse(savedTeacher);
    }

    public void delete(Long id) {
        Teacher teacher = teacherRepository.findById(id).orElseThrow();
        teacherRepository.delete(teacher);
    }
}
