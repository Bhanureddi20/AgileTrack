package com.bhanu.agiletrack.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.RequestParam;

import com.bhanu.agiletrack.enums.IssuePriority;
import org.springframework.web.bind.annotation.*;

import com.bhanu.agiletrack.dto.IssueRequest;
import com.bhanu.agiletrack.entity.Issue;
import com.bhanu.agiletrack.entity.IssueHistory;
import com.bhanu.agiletrack.entity.User;
import com.bhanu.agiletrack.service.IssueHistoryService;
import com.bhanu.agiletrack.service.IssueService;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestParam;
import com.bhanu.agiletrack.enums.IssueStatus;
import com.bhanu.agiletrack.enums.IssueType;

@RestController
@RequestMapping("/api/issues")
public class IssueController {

    private final IssueService issueService;
    private final IssueHistoryService historyService;

    public IssueController(IssueService issueService,IssueHistoryService historyService) {
        this.issueService = issueService;
        this.historyService = historyService;
    }

    @PostMapping
    public Issue createIssue(@RequestBody IssueRequest request) {
        return issueService.createIssue(request);
    }

    @GetMapping
    public List<Issue> getAllIssues() {
        return issueService.getAllIssues();
    }

    @GetMapping("/{id}")
    public Issue getIssueById(@PathVariable Long id) {
        return issueService.getIssueById(id);
    }

    @GetMapping("/project/{projectId}")
    public List<Issue> getIssuesByProject(@PathVariable Long projectId) {
        return issueService.getIssuesByProject(projectId);
    }
    @PatchMapping("/{id}/status")
    public Issue updateStatus(
            @PathVariable Long id,
            @RequestParam IssueStatus status) {

        return issueService.updateStatus(id, status);
    }
    
    @PatchMapping("/{id}/priority")
    public Issue updateIssuePriority(
            @PathVariable Long id,
            @RequestParam IssuePriority priority) {

        return issueService.updatePriority(id, priority);
    }
    
    @PatchMapping("/{id}/assignee")
    public Issue updateIssueAssignee(
            @PathVariable Long id,
            @RequestParam Long assigneeId) {

        return issueService.updateAssignee(id, assigneeId);
    }
    @PatchMapping("/{issueId}/sprint/{sprintId}")
    public Issue addIssueToSprint(
            @PathVariable Long issueId,
            @PathVariable Long sprintId) {

        return issueService.addIssueToSprint(issueId, sprintId);
    }
    
    @GetMapping("/sprint/{sprintId}")
    public List<Issue> getIssuesBySprint(
            @PathVariable Long sprintId) {

        return issueService.getIssuesBySprint(sprintId);
    }
    @GetMapping("/{issueId}/history")
    public List<IssueHistory> getIssueHistory(@PathVariable Long issueId) {
        return historyService.getHistoryByIssue(issueId);
    }
    
    @GetMapping("/project/{projectId}/backlog")
    public List<Issue> getProjectBacklog(
            @PathVariable Long projectId) {

        return issueService.getProjectBacklog(projectId);
    }
    
    @GetMapping("/project/{projectId}/status")
    public List<Issue> getIssuesByStatus(
            @PathVariable Long projectId,
            @RequestParam IssueStatus status) {

        return issueService.getIssuesByStatus(projectId, status);
    }

    @GetMapping("/project/{projectId}/priority")
    public List<Issue> getIssuesByPriority(
            @PathVariable Long projectId,
            @RequestParam IssuePriority priority) {

        return issueService.getIssuesByPriority(projectId, priority);
    }

    @GetMapping("/project/{projectId}/type")
    public List<Issue> getIssuesByType(
            @PathVariable Long projectId,
            @RequestParam IssueType issueType) {

        return issueService.getIssuesByType(projectId, issueType);
    }
    @GetMapping("/pagination")
    public Page<Issue> getIssuesWithPagination(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "createdAt") String sortBy,
            @RequestParam(defaultValue = "desc") String direction) {

        return issueService.getIssuesWithPagination(
                page, size, sortBy, direction);
    }
    
    @GetMapping("/search")
    public List<Issue> searchIssues(@RequestParam String keyword) {

        return issueService.searchIssues(keyword);
    }
}