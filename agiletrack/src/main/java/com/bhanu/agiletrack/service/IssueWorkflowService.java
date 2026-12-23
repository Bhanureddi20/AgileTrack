package com.bhanu.agiletrack.service;

import org.springframework.stereotype.Service;

import com.bhanu.agiletrack.enums.IssueStatus;
@Service
public class IssueWorkflowService {

    public boolean isValidTransition(
            IssueStatus currentStatus,
            IssueStatus newStatus) {

        switch (currentStatus) {

            case TO_DO:
                return newStatus == IssueStatus.IN_PROGRESS;

            case IN_PROGRESS:
                return newStatus == IssueStatus.IN_REVIEW
                        || newStatus == IssueStatus.TO_DO;

            case IN_REVIEW:
                return newStatus == IssueStatus.DONE
                        || newStatus == IssueStatus.IN_PROGRESS;

            case DONE:
                return newStatus == IssueStatus.TO_DO;

            default:
                return false;
        }
    }

    public void validateTransition(
            IssueStatus currentStatus,
            IssueStatus newStatus) {

        if (!isValidTransition(currentStatus, newStatus)) {
            throw new RuntimeException(
                    "Invalid workflow transition: "
                    + currentStatus + " -> " + newStatus);
        }
    }
}