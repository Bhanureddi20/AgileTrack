package com.bhanu.agiletrack.dto;

public class SprintReportDTO {

    private Long sprintId;
    private String sprintName;
    private long totalIssues;
    private long completedIssues;
    private long incompleteIssues;
    private double completionPercentage;

    public SprintReportDTO(
            Long sprintId,
            String sprintName,
            long totalIssues,
            long completedIssues,
            long incompleteIssues,
            double completionPercentage) {

        this.sprintId = sprintId;
        this.sprintName = sprintName;
        this.totalIssues = totalIssues;
        this.completedIssues = completedIssues;
        this.incompleteIssues = incompleteIssues;
        this.completionPercentage = completionPercentage;
    }

    public Long getSprintId() {
        return sprintId;
    }

    public String getSprintName() {
        return sprintName;
    }

    public long getTotalIssues() {
        return totalIssues;
    }

    public long getCompletedIssues() {
        return completedIssues;
    }

    public long getIncompleteIssues() {
        return incompleteIssues;
    }

    public double getCompletionPercentage() {
        return completionPercentage;
    }
}