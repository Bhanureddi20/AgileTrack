package com.bhanu.agiletrack.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.bhanu.agiletrack.entity.Comment;
import com.bhanu.agiletrack.service.CommentService;

@RestController
@RequestMapping("/api/comments")
public class CommentController {

    private final CommentService commentService;

    public CommentController(CommentService commentService) {
        this.commentService = commentService;
    }

    @PostMapping("/issue/{issueId}/user/{userId}")
    public Comment addComment(
            @PathVariable Long issueId,
            @PathVariable Long userId,
            @RequestBody CommentRequest request) {

        return commentService.addComment(
                issueId, userId, request.getContent());
    }

    @GetMapping("/issue/{issueId}")
    public List<Comment> getCommentsByIssue(
            @PathVariable Long issueId) {

        return commentService.getCommentsByIssue(issueId);
    }

    public static class CommentRequest {

        private String content;

        public String getContent() {
            return content;
        }

        public void setContent(String content) {
            this.content = content;
        }
    }
}
