package com.example.lms.controller;


import com.example.lms.dto.CreateTeacherRequest;
import com.example.lms.dto.TeacherResponse;
import com.example.lms.service.TeacherService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/teachers")
public class TeacherController {
    private final TeacherService teacherService;

    public TeacherController(TeacherService teacherService) {
        this.teacherService = teacherService;
    }

    @PostMapping
    public TeacherResponse create(@RequestBody CreateTeacherRequest request) {
        return teacherService.create(request);
    }
}
