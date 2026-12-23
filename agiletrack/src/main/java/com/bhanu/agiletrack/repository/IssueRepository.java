
package com.bhanu.agiletrack.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bhanu.agiletrack.entity.Issue;
import com.bhanu.agiletrack.enums.IssueStatus;
import com.bhanu.agiletrack.enums.IssueType;
import com.bhanu.agiletrack.enums.IssuePriority;

public interface IssueRepository extends JpaRepository<Issue, Long> {

    List<Issue> findByProject_Id(Long projectId);

    List<Issue> findBySprint_Id(Long sprintId);

    long countByProject_Id(Long projectId);

    long countByProject_IdAndStatus(
            Long projectId,
            IssueStatus status);

    long countByProject_IdAndPriority(
            Long projectId,
            IssuePriority priority);
    
    long countBySprint_Id(Long sprintId);

    long countBySprint_IdAndStatus(Long sprintId, IssueStatus status);
    List<Issue> findByProject_IdAndSprintIsNull(Long projectId);
    
    List<Issue> findByProject_IdAndStatus(
            Long projectId, IssueStatus status);

    List<Issue> findByProject_IdAndPriority(
            Long projectId, IssuePriority priority);

    List<Issue> findByProject_IdAndIssueType(
            Long projectId, IssueType issueType);
    
    
    List<Issue> findBySummaryContainingIgnoreCaseOrDescriptionContainingIgnoreCase(
            String summary,
            String description
    );
}
