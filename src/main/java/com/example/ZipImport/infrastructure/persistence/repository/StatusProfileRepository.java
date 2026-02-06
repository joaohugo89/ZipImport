package com.example.ZipImport.infrastructure.persistence.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.ZipImport.infrastructure.persistence.entity.StatusProfileEntity;

public interface StatusProfileRepository 
        extends JpaRepository<StatusProfileEntity, Long> {

    Optional<StatusProfileEntity> 
        findTopByOrderByImportedAtDesc();
}