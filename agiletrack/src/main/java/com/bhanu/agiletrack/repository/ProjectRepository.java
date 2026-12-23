package com.bhanu.agiletrack.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.bhanu.agiletrack.entity.Project;

public interface ProjectRepository extends JpaRepository<Project, Long> {

    boolean existsByProjectKey(String projectKey);
}