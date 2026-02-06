package com.example.ZipImport.infrastructure.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import com.example.ZipImport.infrastructure.persistence.entity.ExperienceEntity;

public interface ExperienceRepository extends JpaRepository<ExperienceEntity, Long> {
    @Modifying
    @Query("DELETE FROM ExperienceEntity")
    void deleteAllExperiences();
}
