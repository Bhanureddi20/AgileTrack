package com.bhanu.agiletrack.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.bhanu.agiletrack.entity.Project;
import com.bhanu.agiletrack.repository.ProjectRepository;

@Service
public class ProjectService {

    private final ProjectRepository projectRepository;

    public ProjectService(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    public Project createProject(Project project) {

        if (projectRepository.existsByProjectKey(project.getProjectKey())) {
            throw new RuntimeException("Project key already exists");
        }

        return projectRepository.save(project);
    }

    public List<Project> getAllProjects() {
        return projectRepository.findAll();
    }

    public Project getProjectById(Long id) {
        return projectRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Project not found"));
    }
}