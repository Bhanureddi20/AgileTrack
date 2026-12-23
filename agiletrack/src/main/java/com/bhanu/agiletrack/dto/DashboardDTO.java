
package com.bhanu.agiletrack.dto;

public class DashboardDTO {

    private Long projectId;
    private long totalIssues;
    private long todoIssues;
    private long inProgressIssues;
    private long completedIssues;
    private long highPriorityIssues;
    private long criticalPriorityIssues;

    public DashboardDTO(
            Long projectId,
            long totalIssues,
            long todoIssues,
            long inProgressIssues,
            long completedIssues,
            long highPriorityIssues,
            long criticalPriorityIssues) {

        this.projectId = projectId;
        this.totalIssues = totalIssues;
        this.todoIssues = todoIssues;
        this.inProgressIssues = inProgressIssues;
        this.completedIssues = completedIssues;
        this.highPriorityIssues = highPriorityIssues;
        this.criticalPriorityIssues = criticalPriorityIssues;
    }

    public Long getProjectId() {
        return projectId;
    }

    public long getTotalIssues() {
        return totalIssues;
    }

    public long getTodoIssues() {
        return todoIssues;
    }

    public long getInProgressIssues() {
        return inProgressIssues;
    }

    public long getCompletedIssues() {
        return completedIssues;
    }

    public long getHighPriorityIssues() {
        return highPriorityIssues;
    }

    public long getCriticalPriorityIssues() {
        return criticalPriorityIssues;
    }
}
