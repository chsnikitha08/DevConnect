package com.devconnect.DevConnect.dto.project;

import java.time.LocalDateTime;
import java.util.List;

public record ProjectResponseDTO(
        Long projectId,
        String projectTitle,
        String description,
        String githubUrl,
        LocalDateTime createdAt,
        Long ownerId,
        String ownerName,
        List<SkillResponseDTO> techStack) {
    public record SkillResponseDTO(
            Long id,
            String name) {
    }
}