package com.bhanu.agiletrack.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.bhanu.agiletrack.entity.Issue;
import com.bhanu.agiletrack.entity.IssueHistory;
import com.bhanu.agiletrack.entity.User;
import com.bhanu.agiletrack.repository.IssueHistoryRepository;
import com.bhanu.agiletrack.repository.IssueRepository;
import com.bhanu.agiletrack.repository.UserRepository;

@Service
public class IssueHistoryService {

    private final IssueHistoryRepository historyRepository;
    private final IssueRepository issueRepository;
    private final UserRepository userRepository;

    public IssueHistoryService(
            IssueHistoryRepository historyRepository,
            IssueRepository issueRepository,
            UserRepository userRepository) {

        this.historyRepository = historyRepository;
        this.issueRepository = issueRepository;
        this.userRepository = userRepository;
    }

    public IssueHistory recordChange(
            Long issueId,
            Long userId,
            String fieldName,
            String oldValue,
            String newValue) {

        Issue issue = issueRepository.findById(issueId)
                .orElseThrow(() -> new RuntimeException("Issue not found"));

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        IssueHistory history = new IssueHistory();

        history.setIssue(issue);
        history.setChangedBy(user);
        history.setFieldName(fieldName);
        history.setOldValue(oldValue);
        history.setNewValue(newValue);

        return historyRepository.save(history);
    }

    public List<IssueHistory> getHistoryByIssue(Long issueId) {

        if (!issueRepository.existsById(issueId)) {
            throw new RuntimeException("Issue not found");
        }

        return historyRepository.findByIssue_IdOrderByChangedAtDesc(issueId);
    }
}