package com.example.lms.controller;

import com.example.lms.dto.CreateScheduleRequest;
import com.example.lms.dto.ScheduleResponse;
import com.example.lms.dto.UpdateScheduleRequest;
import com.example.lms.service.ScheduleService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/schedules")
public class ScheduleController {
    private final ScheduleService scheduleService;

    public ScheduleController(ScheduleService scheduleService) {
        this.scheduleService = scheduleService;
    }

    @PostMapping
    public ScheduleResponse create(@Valid @RequestBody CreateScheduleRequest request) {
        return scheduleService.create(request);
    }

    @GetMapping("/{id}")
    public ScheduleResponse getById(@PathVariable Long id) {
        return scheduleService.getById(id);
    }

    @GetMapping
    public List<ScheduleResponse> getAll() {
        return scheduleService.getAll();
    }

    @PutMapping("/{id}")
    public ScheduleResponse update(
            @PathVariable Long id,
            @Valid @RequestBody UpdateScheduleRequest request
    ) {
        return scheduleService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        scheduleService.delete(id);
    }
}