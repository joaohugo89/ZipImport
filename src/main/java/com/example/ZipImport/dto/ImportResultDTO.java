package com.example.ZipImport.dto;

import java.util.List;

import com.example.ZipImport.infrastructure.persistence.entity.CertificationEntity;
import com.example.ZipImport.infrastructure.persistence.entity.ExperienceEntity;
import com.example.ZipImport.infrastructure.persistence.entity.ProfileEntity;

public record ImportResultDTO(
    String status,
    ProfileEntity profile,
    List<ExperienceEntity> experiences,
    List<CertificationEntity> certifications
) {}
