
package com.bhanu.agiletrack.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.bhanu.agiletrack.entity.Project;
import com.bhanu.agiletrack.entity.Sprint;
import com.bhanu.agiletrack.enums.SprintStatus;
import com.bhanu.agiletrack.repository.ProjectRepository;
import com.bhanu.agiletrack.repository.SprintRepository;

@Service
public class SprintService {

    private final SprintRepository sprintRepository;
    private final ProjectRepository projectRepository;

    public SprintService(
            SprintRepository sprintRepository,
            ProjectRepository projectRepository) {

        this.sprintRepository = sprintRepository;
        this.projectRepository = projectRepository;
    }

    public Sprint createSprint(
            String sprintName,
            String goal,
            java.time.LocalDate startDate,
            java.time.LocalDate endDate,
            Long projectId) {

        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new RuntimeException("Project not found"));

        Sprint sprint = new Sprint();

        sprint.setSprintName(sprintName);
        sprint.setGoal(goal);
        sprint.setStartDate(startDate);
        sprint.setEndDate(endDate);
        sprint.setStatus(SprintStatus.PLANNED);
        sprint.setProject(project);

        return sprintRepository.save(sprint);
    }

    public List<Sprint> getAllSprints() {
        return sprintRepository.findAll();
    }

    public Sprint getSprintById(Long id) {
        return sprintRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Sprint not found"));
    }

    public List<Sprint> getSprintsByProject(Long projectId) {

        if (!projectRepository.existsById(projectId)) {
            throw new RuntimeException("Project not found");
        }

        return sprintRepository.findByProject_Id(projectId);
    }


public Sprint updateSprintStatus(Long sprintId, SprintStatus status) {

    Sprint sprint = sprintRepository.findById(sprintId)
            .orElseThrow(() -> new RuntimeException("Sprint not found"));

    if (status == SprintStatus.ACTIVE) {

        boolean activeSprintExists =
                sprintRepository.existsByProject_IdAndStatusAndIdNot(
                        sprint.getProject().getId(),
                        SprintStatus.ACTIVE,
                        sprintId);

        if (activeSprintExists) {
            throw new RuntimeException(
                    "Another active sprint already exists in this project");
        }
    }

    sprint.setStatus(status);

    return sprintRepository.save(sprint);
}

}
