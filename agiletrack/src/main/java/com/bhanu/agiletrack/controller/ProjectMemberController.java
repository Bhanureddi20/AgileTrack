package com.bhanu.agiletrack.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.bhanu.agiletrack.entity.ProjectMember;
import com.bhanu.agiletrack.service.ProjectMemberService;

@RestController
@RequestMapping("/api/project-members")
public class ProjectMemberController {

    private final ProjectMemberService memberService;

    public ProjectMemberController(ProjectMemberService memberService) {
        this.memberService = memberService;
    }

    @PostMapping("/project/{projectId}/user/{userId}")
    public ProjectMember addMember(
            @PathVariable Long projectId,
            @PathVariable Long userId,
            @RequestParam String projectRole) {

        return memberService.addMember(projectId, userId, projectRole);
    }

    @GetMapping("/project/{projectId}")
    public List<ProjectMember> getProjectMembers(
            @PathVariable Long projectId) {

        return memberService.getProjectMembers(projectId);
    }
}