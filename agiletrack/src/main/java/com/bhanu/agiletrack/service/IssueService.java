package com.bhanu.agiletrack.service;

import java.util.List;

import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.bhanu.agiletrack.dto.IssueRequest;
import com.bhanu.agiletrack.entity.Issue;
import com.bhanu.agiletrack.entity.Project;
import com.bhanu.agiletrack.entity.Sprint;
import com.bhanu.agiletrack.entity.User;
import com.bhanu.agiletrack.enums.IssuePriority;
import com.bhanu.agiletrack.enums.IssueStatus;
import com.bhanu.agiletrack.enums.IssueType;
import com.bhanu.agiletrack.repository.IssueRepository;
import com.bhanu.agiletrack.repository.ProjectRepository;
import com.bhanu.agiletrack.repository.SprintRepository;
import com.bhanu.agiletrack.repository.UserRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

@Service
public class IssueService {

    private final IssueRepository issueRepository;
    private final ProjectRepository projectRepository;
    private final UserRepository userRepository;
    private final SprintRepository sprintRepository;
    private final IssueHistoryService historyService;
    private final IssueWorkflowService workflowService;

    public IssueService(
            IssueRepository issueRepository,
            ProjectRepository projectRepository,
            UserRepository userRepository,SprintRepository sprintRepository,
            IssueHistoryService historyService,IssueWorkflowService workflowService) {

        this.issueRepository = issueRepository;
        this.projectRepository = projectRepository;
        this.userRepository = userRepository;
        this.sprintRepository=sprintRepository;
        this.historyService = historyService;
        this.workflowService = workflowService;
    }

    public Issue createIssue(IssueRequest request) {

        Project project = projectRepository.findById(request.getProjectId())
                .orElseThrow(() -> new RuntimeException("Project not found"));

        Issue issue = new Issue();

        issue.setSummary(request.getSummary());
        issue.setDescription(request.getDescription());
        issue.setIssueType(request.getIssueType());
        issue.setProject(project);

        if (request.getPriority() != null) {
            issue.setPriority(request.getPriority());
        }

        if (request.getAssigneeId() != null) {
            User user = userRepository.findById(request.getAssigneeId())
                    .orElseThrow(() -> new RuntimeException("Assignee not found"));

            issue.setAssignee(user);
        }

        return issueRepository.save(issue);
    }

    public List<Issue> getAllIssues() {
        return issueRepository.findAll();
    }

    public Issue getIssueById(Long id) {
        return issueRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Issue not found"));
    }

    public List<Issue> getIssuesByProject(Long projectId) {

        if (!projectRepository.existsById(projectId)) {
            throw new RuntimeException("Project not found");
        }

        return issueRepository.findByProject_Id(projectId);
    }
    public Issue updateStatus(Long issueId, IssueStatus status) {

        Issue issue = issueRepository.findById(issueId)
                .orElseThrow(() -> new RuntimeException("Issue not found"));

        IssueStatus oldStatus = issue.getStatus();

        workflowService.validateTransition(oldStatus, status);

        issue.setStatus(status);

        Issue updatedIssue = issueRepository.save(issue);

        historyService.recordChange(
                issueId,
                1L,
                "STATUS",
                oldStatus.name(),
                status.name()
        );

        return updatedIssue;
    }
    
    public Issue updatePriority(Long issueId, IssuePriority priority) {

        Issue issue = issueRepository.findById(issueId)
                .orElseThrow(() -> new RuntimeException("Issue not found"));

        IssuePriority oldPriority = issue.getPriority();

        issue.setPriority(priority);

        Issue updatedIssue = issueRepository.save(issue);

        historyService.recordChange(
                issueId,
                1L,
                "PRIORITY",
                oldPriority.name(),
                priority.name()
        );

        return updatedIssue;
    }
    
    public Issue updateAssignee(Long issueId, Long assigneeId) {

        Issue issue = issueRepository.findById(issueId)
                .orElseThrow(() -> new RuntimeException("Issue not found"));

        User oldAssignee = issue.getAssignee();

        User newAssignee = userRepository.findById(assigneeId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        issue.setAssignee(newAssignee);

        Issue updatedIssue = issueRepository.save(issue);

        historyService.recordChange(
                issueId,
                1L,
                "ASSIGNEE",
                oldAssignee != null ? oldAssignee.getFullName() : "Unassigned",
                newAssignee.getFullName()
        );

        return updatedIssue;
    }
    
    public Issue addIssueToSprint(Long issueId, Long sprintId) {

        Issue issue = issueRepository.findById(issueId)
                .orElseThrow(() -> new RuntimeException("Issue not found"));

        Sprint sprint = sprintRepository.findById(sprintId)
                .orElseThrow(() -> new RuntimeException("Sprint not found"));

        if (!issue.getProject().getId().equals(sprint.getProject().getId())) {
            throw new RuntimeException(
                    "Issue and Sprint must belong to the same project");
        }

        issue.setSprint(sprint);

        return issueRepository.save(issue);
    }
    
    public List<Issue> getIssuesBySprint(Long sprintId) {

        if (!sprintRepository.existsById(sprintId)) {
            throw new RuntimeException("Sprint not found");
        }

        return issueRepository.findBySprint_Id(sprintId);
    }
    public List<Issue> getProjectBacklog(Long projectId) {

        if (!projectRepository.existsById(projectId)) {
            throw new RuntimeException("Project not found");
        }

        return issueRepository.findByProject_IdAndSprintIsNull(projectId);
    }
    
    public List<Issue> getIssuesByStatus(Long projectId, IssueStatus status) {

        if (!projectRepository.existsById(projectId)) {
            throw new RuntimeException("Project not found");
        }

        return issueRepository.findByProject_IdAndStatus(projectId, status);
    }

    public List<Issue> getIssuesByPriority(Long projectId, IssuePriority priority) {

        if (!projectRepository.existsById(projectId)) {
            throw new RuntimeException("Project not found");
        }

        return issueRepository.findByProject_IdAndPriority(projectId, priority);
    }

    public List<Issue> getIssuesByType(Long projectId, IssueType issueType) {

        if (!projectRepository.existsById(projectId)) {
            throw new RuntimeException("Project not found");
        }

        return issueRepository.findByProject_IdAndIssueType(projectId, issueType);
    }
    public Page<Issue> getIssuesWithPagination(
            int page,
            int size,
            String sortBy,
            String direction) {

        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        return issueRepository.findAll(pageable);
    }
    
    public List<Issue> searchIssues(String keyword) {

        return issueRepository
                .findBySummaryContainingIgnoreCaseOrDescriptionContainingIgnoreCase(
                        keyword, keyword);
    }
}