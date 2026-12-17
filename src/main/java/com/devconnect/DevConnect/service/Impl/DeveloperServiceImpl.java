
package com.devconnect.DevConnect.service.Impl;

import com.devconnect.DevConnect.dto.developer.CreateDeveloperRequestDTO;
import com.devconnect.DevConnect.dto.developer.DeveloperResponseDTO;
import com.devconnect.DevConnect.exception.ResourceNotFoundException;
import com.devconnect.DevConnect.model.Developer;
import com.devconnect.DevConnect.repository.DeveloperRepository;
import com.devconnect.DevConnect.service.DeveloperService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.Map;

@Service
public class DeveloperServiceImpl implements DeveloperService {

    private final DeveloperRepository developerRepository;

    public DeveloperServiceImpl(DeveloperRepository developerRepository) {
        this.developerRepository = developerRepository;
    }

    @Override
    public List<DeveloperResponseDTO> getAllDevelopers() {
        return developerRepository.findAll()
                .stream()
                .map(DeveloperResponseDTO::from)
                .toList();
    }

    @Override
    public DeveloperResponseDTO getDeveloperById(Long developerId) {
        Developer developer = developerRepository.findById(developerId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Developer", "id", developerId));

        return DeveloperResponseDTO.from(developer);
    }

    @Override
    public List<DeveloperResponseDTO> getDevelopersBySkill(String skill) {
        return developerRepository.getDeveloperBySkill(skill)
                .stream()
                .map(DeveloperResponseDTO::from)
                .toList();
    }

    @Override
    public DeveloperResponseDTO createDeveloper(
            CreateDeveloperRequestDTO request) {

        if (developerRepository.existsByEmailOrPhoneNumber(
                request.getEmail(), request.getPhoneNumber())) {
            return null;
        }

        Developer newDeveloper = new Developer();
        newDeveloper.setName(request.getName());
        newDeveloper.setEmail(request.getEmail());
        newDeveloper.setPhoneNumber(request.getPhoneNumber());
        newDeveloper.setBio(request.getBio());
        newDeveloper.setLinkedInURL(request.getLinkedInUrl());
        newDeveloper.setGitHubURL(request.getGithubUrl());
        newDeveloper.setYearsOfExperience(request.getYearsOfExperience());

        Developer savedDeveloper = developerRepository.save(newDeveloper);

        return DeveloperResponseDTO.from(savedDeveloper);
    }

    @Override
    public DeveloperResponseDTO replaceDeveloper(
            Long developerId,
            CreateDeveloperRequestDTO request) {

        Developer developer = developerRepository.findById(developerId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Developer", "id", developerId));

        Optional<Developer> existingEmail = developerRepository.findByEmail(request.getEmail());

        if (existingEmail.isPresent()
                && !existingEmail.get().getDeveloperId().equals(developerId)) {
            throw new IllegalArgumentException("Email already exists");
        }

        developer.setName(request.getName());
        developer.setEmail(request.getEmail());
        developer.setPhoneNumber(request.getPhoneNumber());
        developer.setBio(request.getBio());
        developer.setGitHubURL(request.getGithubUrl());
        developer.setLinkedInURL(request.getLinkedInUrl());
        developer.setYearsOfExperience(request.getYearsOfExperience());

        return DeveloperResponseDTO.from(
                developerRepository.save(developer));
    }

    @Override
    public DeveloperResponseDTO updateDeveloper(
            Long developerId,
            Map<String, Object> updatedValues) {

        Developer developer = developerRepository.findById(developerId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Developer", "id", developerId));

        updatedValues.forEach((key, value) -> {
            switch (key) {
                case "name" -> developer.setName((String) value);
                case "email" -> developer.setEmail((String) value);
                case "phoneNumber" -> developer.setPhoneNumber((String) value);
                case "bio" -> developer.setBio((String) value);
                case "githubUrl" -> developer.setGitHubURL((String) value);
                case "linkedInUrl" -> developer.setLinkedInURL((String) value);
                case "yearsOfExperience" ->
                    developer.setYearsOfExperience(
                            value == null ? null
                                    : Double.valueOf(value.toString()));
                default -> throw new IllegalArgumentException(
                        "Invalid field: " + key);
            }
        });

        return DeveloperResponseDTO.from(
                developerRepository.save(developer));
    }
}
