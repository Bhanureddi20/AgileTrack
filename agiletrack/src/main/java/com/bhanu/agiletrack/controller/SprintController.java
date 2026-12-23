
package com.bhanu.agiletrack.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.bhanu.agiletrack.entity.Sprint;
import com.bhanu.agiletrack.enums.SprintStatus;
import com.bhanu.agiletrack.service.SprintService;

@RestController
@RequestMapping("/api/sprints")
public class SprintController {

    private final SprintService sprintService;

    public SprintController(SprintService sprintService) {
        this.sprintService = sprintService;
    }

    @PostMapping
    public Sprint createSprint(@RequestBody SprintRequest request) {

        return sprintService.createSprint(
                request.getSprintName(),
                request.getGoal(),
                request.getStartDate(),
                request.getEndDate(),
                request.getProjectId()
        );
    }

    @GetMapping
    public List<Sprint> getAllSprints() {
        return sprintService.getAllSprints();
    }

    @GetMapping("/{id}")
    public Sprint getSprintById(@PathVariable Long id) {
        return sprintService.getSprintById(id);
    }

    @GetMapping("/project/{projectId}")
    public List<Sprint> getSprintsByProject(@PathVariable Long projectId) {
        return sprintService.getSprintsByProject(projectId);
    }

    @PatchMapping("/{id}/status")
    public Sprint updateSprintStatus(
            @PathVariable Long id,
            @RequestParam SprintStatus status) {

        return sprintService.updateSprintStatus(id, status);
    }

    public static class SprintRequest {

        private String sprintName;
        private String goal;
        private LocalDate startDate;
        private LocalDate endDate;
        private Long projectId;

        public String getSprintName() {
            return sprintName;
        }

        public void setSprintName(String sprintName) {
            this.sprintName = sprintName;
        }

        public String getGoal() {
            return goal;
        }

        public void setGoal(String goal) {
            this.goal = goal;
        }

        public LocalDate getStartDate() {
            return startDate;
        }

        public void setStartDate(LocalDate startDate) {
            this.startDate = startDate;
        }

        public LocalDate getEndDate() {
            return endDate;
        }

        public void setEndDate(LocalDate endDate) {
            this.endDate = endDate;
        }

        public Long getProjectId() {
            return projectId;
        }

        public void setProjectId(Long projectId) {
            this.projectId = projectId;
        }
    }
}
