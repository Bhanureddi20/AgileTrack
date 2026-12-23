package com.bhanu.agiletrack.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.bhanu.agiletrack.entity.IssueHistory;

@Repository
public interface IssueHistoryRepository extends JpaRepository<IssueHistory, Long> {

    List<IssueHistory> findByIssue_Id(Long issueId);

    List<IssueHistory> findByIssue_IdOrderByChangedAtDesc(Long issueId);
}