package com.example.ZipImport.application.service;

import java.io.IOException;
import java.nio.file.*;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.ZipImport.application.mapper.CertificationMapper;
import com.example.ZipImport.application.mapper.ExperienceMapper;
import com.example.ZipImport.application.mapper.ProfileMapper;
import com.example.ZipImport.dto.ImportResultDTO;
import com.example.ZipImport.exception.ImportException;
import com.example.ZipImport.infrastructure.parser.CertificationCsvParser;
import com.example.ZipImport.infrastructure.parser.ExperienceCsvParser;
import com.example.ZipImport.infrastructure.parser.ProfileCsvParser;
import com.example.ZipImport.infrastructure.persistence.entity.StatusProfileEntity;
import com.example.ZipImport.infrastructure.persistence.mapper.CertificationEntityMapper;
import com.example.ZipImport.infrastructure.persistence.mapper.ExperienceEntityMapper;
import com.example.ZipImport.infrastructure.persistence.mapper.ProfileEntityMapper;
import com.example.ZipImport.infrastructure.persistence.repository.CertificationRepository;
import com.example.ZipImport.infrastructure.persistence.repository.ExperienceRepository;
import com.example.ZipImport.infrastructure.persistence.repository.ProfileRepository;
import com.example.ZipImport.infrastructure.persistence.repository.StatusProfileRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class LinkedinZipImportService {

    private final ExperienceCsvParser experienceCsvParser;
    private final ProfileCsvParser profileCsvParser;
    private final CertificationCsvParser certificationCsvParser;
    
    private final ExperienceRepository experienceRepository;
    private final ProfileRepository profileRepository;
    private final CertificationRepository certificationRepository;
    private final StatusProfileRepository statusProfileRepository;


    public ImportResultDTO importZip(MultipartFile zipFile) {
        try {
            Path tempDir = Files.createTempDirectory("linkedin-");
            unzip(zipFile, tempDir);

            //Profile Parsing
            var profileDTO =  profileCsvParser.parse(tempDir.resolve("Profile.csv"));
            var profileMapper = ProfileMapper.toDomain(profileDTO);
            var profileEntity = ProfileEntityMapper.toEntity(profileMapper);
            System.out.println("Parsed profile for " + profileMapper.getName() + " " + profileMapper.getLastName());
            profileRepository.deleteAll();
            profileRepository.save(profileEntity);

            //Experience Parsing
            var experienceDTOs =
                experienceCsvParser.parse(tempDir.resolve("Positions.csv"));
            var experiences = experienceDTOs.stream()
                .map(ExperienceMapper::toDomain)
                .map(ExperienceEntityMapper::toEntity)
                .toList();
            System.out.println("Parsed " + experiences.size() + " experiences.");
            experienceRepository.deleteAll();
            experienceRepository.saveAll(experiences);

            //Certification Parsing
            var certificationDTOs = 
                certificationCsvParser.parse(tempDir.resolve("Certifications.csv"));
            var certifications = certificationDTOs.stream()
                .map(CertificationMapper::toDomain)
                .map(CertificationEntityMapper::toEntity)
                .toList();
            System.out.println("Parsed " + certifications.size() + " certifications.");
            certificationRepository.deleteAll();
            certificationRepository.saveAll(certifications);


            
            saveHistoryRecord("SUCCESS", experiences.size(), certifications.size());

            return new ImportResultDTO("SUCCESS", profileEntity, experiences, certifications);

        } catch (Exception e) {
            throw new ImportException("LinkedIn import failed", e);
        }
    }

    private void saveHistoryRecord(String status, int experiencesCount, int certificationsCount) {
        var statusProfile = new StatusProfileEntity(status, experiencesCount, certificationsCount);
        statusProfileRepository.save(statusProfile);
    }

    private void unzip(MultipartFile file, Path target) throws IOException {
        try (ZipInputStream zis = new ZipInputStream(file.getInputStream())) {
            ZipEntry entry;
            while ((entry = zis.getNextEntry()) != null) {
                Path resolved = target.resolve(entry.getName()).normalize();
                if (!resolved.startsWith(target)) {
                    throw new RuntimeException("Invalid ZIP entry");
                }
                if (!entry.isDirectory()) {
                    Files.createDirectories(resolved.getParent());
                    Files.copy(zis, resolved);
                }
            }
        }
    }
}
