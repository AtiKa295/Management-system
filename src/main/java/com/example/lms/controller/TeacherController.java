package com.example.lms.controller;


import com.example.lms.dto.CreateTeacherRequest;
import com.example.lms.dto.TeacherResponse;
import com.example.lms.dto.UpdateTeacherRequest;
import com.example.lms.service.TeacherService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/teachers")
public class TeacherController {
    private final TeacherService teacherService;

    public TeacherController(TeacherService teacherService) {
        this.teacherService = teacherService;
    }

    @PostMapping
    public TeacherResponse create(@Valid @RequestBody CreateTeacherRequest request) {
        return teacherService.create(request);
    }

    @GetMapping("/{id}")
    public TeacherResponse getById(@PathVariable Long id) {
        return teacherService.getById(id);
    }

    @GetMapping
    public List<TeacherResponse> getAll() {
        return teacherService.getAll();
    }

    @PutMapping("/{id}")
    public TeacherResponse update(
            @PathVariable Long id,
            @Valid @RequestBody UpdateTeacherRequest request
            ) {
        return teacherService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        teacherService.delete(id);
    }
}
