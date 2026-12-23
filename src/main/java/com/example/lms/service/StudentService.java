package com.example.lms.service;

import com.example.lms.dto.CreateStudentRequest;
import com.example.lms.dto.StudentResponse;
import com.example.lms.dto.UpdateStudentRequest;
import com.example.lms.entity.Group;
import com.example.lms.entity.Student;
import com.example.lms.mapper.StudentMapper;
import com.example.lms.repository.GroupRepository;
import com.example.lms.repository.StudentRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class StudentService {
    private final StudentRepository studentRepository;
    private final GroupRepository groupRepository;
    private final StudentMapper studentMapper;

    public StudentService(
            StudentRepository studentRepository,
            GroupRepository groupRepository,
            StudentMapper studentMapper
    ) {
        this.studentRepository = studentRepository;
        this.groupRepository = groupRepository;
        this.studentMapper = studentMapper;
    }

    @Transactional
    public StudentResponse create(CreateStudentRequest request) {
        Student student = studentMapper.toEntity(request);
        student.setGroups(findGroups(request.groupIds()));

        Student savedStudent = studentRepository.save(student);
        return studentMapper.toResponse(savedStudent);
    }

    @Transactional(readOnly = true)
    public StudentResponse getById(Long id) {
        Student student = findStudent(id);
        return studentMapper.toResponse(student);
    }

    @Transactional(readOnly = true)
    public List<StudentResponse> getAll() {
        return studentMapper.toResponses(studentRepository.findAll());
    }

    @Transactional
    public StudentResponse update(Long id, UpdateStudentRequest request) {
        Student student = findStudent(id);
        studentMapper.updateStudent(request, student);
        student.setGroups(findGroups(request.groupIds()));

        Student savedStudent = studentRepository.save(student);
        return studentMapper.toResponse(savedStudent);
    }

    @Transactional
    public void delete(Long id) {
        studentRepository.delete(findStudent(id));
    }

    private Student findStudent(Long id) {
        return studentRepository.findById(id).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Студент не найден")
        );
    }

    private Set<Group> findGroups(Set<Long> groupIds) {
        List<Group> groups = groupRepository.findAllById(groupIds);
        if (groups.size() != groupIds.size()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Одна или несколько групп не найдены"
            );
        }
        return new HashSet<>(groups);
    }
}