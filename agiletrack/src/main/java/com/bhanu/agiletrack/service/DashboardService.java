
package com.bhanu.agiletrack.service;

import org.springframework.stereotype.Service;

import com.bhanu.agiletrack.dto.DashboardDTO;
import com.bhanu.agiletrack.enums.IssueStatus;
import com.bhanu.agiletrack.enums.IssuePriority;
import com.bhanu.agiletrack.repository.IssueRepository;
import com.bhanu.agiletrack.repository.ProjectRepository;

@Service
public class DashboardService {

    private final IssueRepository issueRepository;
    private final ProjectRepository projectRepository;

    public DashboardService(
            IssueRepository issueRepository,
            ProjectRepository projectRepository) {

        this.issueRepository = issueRepository;
        this.projectRepository = projectRepository;
    }

    public DashboardDTO getProjectDashboard(Long projectId) {

        if (!projectRepository.existsById(projectId)) {
            throw new RuntimeException("Project not found");
        }

        long totalIssues =
                issueRepository.countByProject_Id(projectId);

        long todoIssues =
                issueRepository.countByProject_IdAndStatus(
                        projectId, IssueStatus.TO_DO);

        long inProgressIssues =
                issueRepository.countByProject_IdAndStatus(
                        projectId, IssueStatus.IN_PROGRESS);

        long completedIssues =
                issueRepository.countByProject_IdAndStatus(
                        projectId, IssueStatus.DONE);

        long highPriorityIssues =
                issueRepository.countByProject_IdAndPriority(
                        projectId, IssuePriority.HIGH);

        long criticalPriorityIssues =
                issueRepository.countByProject_IdAndPriority(
                        projectId, IssuePriority.CRITICAL);

        return new DashboardDTO(
                projectId,
                totalIssues,
                todoIssues,
                inProgressIssues,
                completedIssues,
                highPriorityIssues,
                criticalPriorityIssues);
    }
}
