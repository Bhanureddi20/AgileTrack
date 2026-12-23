package com.bhanu.agiletrack.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.bhanu.agiletrack.entity.Project;
import com.bhanu.agiletrack.entity.ProjectMember;
import com.bhanu.agiletrack.entity.User;
import com.bhanu.agiletrack.repository.ProjectMemberRepository;
import com.bhanu.agiletrack.repository.ProjectRepository;
import com.bhanu.agiletrack.repository.UserRepository;

@Service
public class ProjectMemberService {

    private final ProjectMemberRepository memberRepository;
    private final ProjectRepository projectRepository;
    private final UserRepository userRepository;

    public ProjectMemberService(
            ProjectMemberRepository memberRepository,
            ProjectRepository projectRepository,
            UserRepository userRepository) {

        this.memberRepository = memberRepository;
        this.projectRepository = projectRepository;
        this.userRepository = userRepository;
    }

    public ProjectMember addMember(
            Long projectId,
            Long userId,
            String projectRole) {

        if (memberRepository.existsByProject_IdAndUser_Id(
                projectId, userId)) {
            throw new RuntimeException(
                    "User is already a member of this project");
        }

        Project project = projectRepository.findById(projectId)
                .orElseThrow(() ->
                        new RuntimeException("Project not found"));

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        ProjectMember member = new ProjectMember();

        member.setProject(project);
        member.setUser(user);
        member.setProjectRole(projectRole);

        return memberRepository.save(member);
    }

    public List<ProjectMember> getProjectMembers(Long projectId) {

        if (!projectRepository.existsById(projectId)) {
            throw new RuntimeException("Project not found");
        }

        return memberRepository.findByProject_Id(projectId);
    }
}