
package com.devconnect.DevConnect.service.Impl;

import com.devconnect.DevConnect.dto.project.CreateProjectRequestDTO;
import com.devconnect.DevConnect.dto.project.ProjectResponseDTO;
import com.devconnect.DevConnect.model.Developer;
import com.devconnect.DevConnect.model.Project;
import com.devconnect.DevConnect.model.Skill;
import com.devconnect.DevConnect.repository.DeveloperRepository;
import com.devconnect.DevConnect.repository.ProjectRepository;
import com.devconnect.DevConnect.repository.SkillRepository;
import com.devconnect.DevConnect.service.ProjectService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class ProjectServiceImpl implements ProjectService {

    private final ProjectRepository projectRepository;
    private final DeveloperRepository developerRepository;
    private final SkillRepository skillRepository;

    public ProjectServiceImpl(
            ProjectRepository projectRepository,
            DeveloperRepository developerRepository,
            SkillRepository skillRepository) {

        this.projectRepository = projectRepository;
        this.developerRepository = developerRepository;
        this.skillRepository = skillRepository;
    }

    @Override
    public List<ProjectResponseDTO> getAllProjects() {
        return projectRepository.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    @Override
    public ProjectResponseDTO getProjectById(Long id) {
        return projectRepository.findById(id)
                .map(this::toDTO)
                .orElse(null);
    }

    @Override
    public List<ProjectResponseDTO> getProjectsBySkill(String skill) {
        return projectRepository.findProjectsBySkill(skill)
                .stream()
                .map(this::toDTO)
                .toList();
    }

    @Override
    public List<ProjectResponseDTO> getProjectsByDeveloperId(Long id) {
        return projectRepository.findByOwner_DeveloperId(id)
                .stream()
                .map(this::toDTO)
                .toList();
    }

    @Override
    public ProjectResponseDTO createProject(
            CreateProjectRequestDTO request) {

        Developer owner = findOwner(request.ownerId());

        Project project = new Project();
        project.setProjectTitle(request.projectTitle());
        project.setDescription(request.description());
        project.setGithubUrl(request.githubUrl());
        project.setOwner(owner);
        project.setTechStack(findSkills(request.techStackIds()));

        return toDTO(projectRepository.save(project));
    }

    @Override
    public ProjectResponseDTO replaceProject(
            Long id,
            CreateProjectRequestDTO request) {

        Project existing = projectRepository.findById(id)
                .orElse(null);

        if (existing == null) {
            return null;
        }

        existing.setProjectTitle(request.projectTitle());
        existing.setDescription(request.description());
        existing.setGithubUrl(request.githubUrl());
        existing.setOwner(findOwner(request.ownerId()));
        existing.setTechStack(findSkills(request.techStackIds()));

        return toDTO(projectRepository.save(existing));
    }

    @Override
    public ProjectResponseDTO updateProject(
            Long id,
            Map<String, Object> updatedValues) {

        Project existing = projectRepository.findById(id)
                .orElse(null);

        if (existing == null) {
            return null;
        }

        updatedValues.forEach((key, value) -> {
            switch (key) {
                case "projectTitle" ->
                    existing.setProjectTitle((String) value);

                case "description" ->
                    existing.setDescription((String) value);

                case "githubUrl" ->
                    existing.setGithubUrl((String) value);

                case "ownerId" ->
                    existing.setOwner(
                            findOwner(Long.valueOf(value.toString())));

                case "techStackIds" -> {
                    List<Long> ids = ((List<?>) value).stream()
                            .map(item -> Long.valueOf(item.toString()))
                            .toList();

                    existing.setTechStack(findSkills(ids));
                }

                default -> throw new IllegalArgumentException(
                        "Invalid field: " + key);
            }
        });

        return toDTO(projectRepository.save(existing));
    }

    private Developer findOwner(Long ownerId) {
        if (ownerId == null) {
            throw new IllegalArgumentException("Project owner is required");
        }

        return developerRepository.findById(ownerId)
                .orElseThrow(() -> new IllegalArgumentException("Developer not found"));
    }

    private List<Skill> findSkills(List<Long> skillIds) {
        if (skillIds == null) {
            return new ArrayList<>();
        }

        List<Skill> skills = skillRepository.findAllById(skillIds);

        if (skills.size() != skillIds.stream().distinct().count()) {
            throw new IllegalArgumentException("Invalid skill ID");
        }

        return skills;
    }

    private ProjectResponseDTO toDTO(Project project) {
        List<ProjectResponseDTO.SkillResponseDTO> skills = project.getTechStack() == null
                ? List.of()
                : project.getTechStack().stream()
                        .map(skill -> new ProjectResponseDTO.SkillResponseDTO(
                                skill.getId(),
                                skill.getName()))
                        .toList();

        return new ProjectResponseDTO(
                project.getProjectId(),
                project.getProjectTitle(),
                project.getDescription(),
                project.getGithubUrl(),
                project.getCreatedAt(),
                project.getOwner().getDeveloperId(),
                project.getOwner().getName(),
                skills);
    }
}
