package com.example.ZipImport.infrastructure.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.ZipImport.infrastructure.persistence.entity.ExperienceEntity;

public interface ExperienceRepository extends JpaRepository<ExperienceEntity, Long> {
    
}
