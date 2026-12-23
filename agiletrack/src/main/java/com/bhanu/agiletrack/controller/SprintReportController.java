package com.bhanu.agiletrack.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bhanu.agiletrack.dto.SprintReportDTO;
import com.bhanu.agiletrack.service.SprintReportService;

@RestController
@RequestMapping("/api/sprint-reports")
public class SprintReportController {

    private final SprintReportService sprintReportService;

    public SprintReportController(
            SprintReportService sprintReportService) {

        this.sprintReportService = sprintReportService;
    }

    @GetMapping("/{sprintId}")
    public SprintReportDTO getSprintReport(
            @PathVariable Long sprintId) {

        return sprintReportService.getSprintReport(sprintId);
    }
}