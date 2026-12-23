package com.bhanu.agiletrack.service;

import org.springframework.stereotype.Service;

import com.bhanu.agiletrack.dto.SprintReportDTO;
import com.bhanu.agiletrack.entity.Sprint;
import com.bhanu.agiletrack.enums.IssueStatus;
import com.bhanu.agiletrack.repository.IssueRepository;
import com.bhanu.agiletrack.repository.SprintRepository;

@Service
public class SprintReportService {

    private final IssueRepository issueRepository;
    private final SprintRepository sprintRepository;

    public SprintReportService(
            IssueRepository issueRepository,
            SprintRepository sprintRepository) {

        this.issueRepository = issueRepository;
        this.sprintRepository = sprintRepository;
    }

    public SprintReportDTO getSprintReport(Long sprintId) {

        Sprint sprint = sprintRepository.findById(sprintId)
                .orElseThrow(() -> new RuntimeException("Sprint not found"));

        long totalIssues = issueRepository.countBySprint_Id(sprintId);

        long completedIssues =
                issueRepository.countBySprint_IdAndStatus(
                        sprintId, IssueStatus.DONE);

        long incompleteIssues = totalIssues - completedIssues;

        double completionPercentage = totalIssues == 0
                ? 0
                : (completedIssues * 100.0) / totalIssues;

        return new SprintReportDTO(
                sprint.getId(),
                sprint.getSprintName(),
                totalIssues,
                completedIssues,
                incompleteIssues,
                completionPercentage
        );
    }
}