package com.bhanu.agiletrack.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bhanu.agiletrack.entity.Comment;

public interface CommentRepository extends JpaRepository<Comment, Long> {

    List<Comment> findByIssue_Id(Long issueId);
}