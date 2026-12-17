package com.devconnect.DevConnect.service;

import com.devconnect.DevConnect.dto.developer.CreateDeveloperRequestDTO;
import com.devconnect.DevConnect.dto.developer.DeveloperResponseDTO;

import java.util.List;
import java.util.Map;

public interface DeveloperService {

    List<DeveloperResponseDTO> getAllDevelopers();

    DeveloperResponseDTO getDeveloperById(Long developerId);

    List<DeveloperResponseDTO> getDevelopersBySkill(String skill);

    DeveloperResponseDTO createDeveloper(
            CreateDeveloperRequestDTO createDeveloperRequestDTO);

    DeveloperResponseDTO replaceDeveloper(
            Long developerId,
            CreateDeveloperRequestDTO request);

    DeveloperResponseDTO updateDeveloper(
            Long developerId,
            Map<String, Object> updatedValues);
}