
package com.bhanu.agiletrack.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.bhanu.agiletrack.entity.Comment;
import com.bhanu.agiletrack.entity.Issue;
import com.bhanu.agiletrack.entity.User;
import com.bhanu.agiletrack.repository.CommentRepository;
import com.bhanu.agiletrack.repository.IssueRepository;
import com.bhanu.agiletrack.repository.UserRepository;

@Service
public class CommentService {

    private final CommentRepository commentRepository;
    private final IssueRepository issueRepository;
    private final UserRepository userRepository;

    public CommentService(
            CommentRepository commentRepository,
            IssueRepository issueRepository,
            UserRepository userRepository) {

        this.commentRepository = commentRepository;
        this.issueRepository = issueRepository;
        this.userRepository = userRepository;
    }

    public Comment addComment(Long issueId, Long userId, String content) {

        Issue issue = issueRepository.findById(issueId)
                .orElseThrow(() -> new RuntimeException("Issue not found"));

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Comment comment = new Comment();

        comment.setIssue(issue);
        comment.setUser(user);
        comment.setContent(content);

        return commentRepository.save(comment);
    }

    public List<Comment> getCommentsByIssue(Long issueId) {

        if (!issueRepository.existsById(issueId)) {
            throw new RuntimeException("Issue not found");
        }

        return commentRepository.findByIssue_Id(issueId);
    }
}
