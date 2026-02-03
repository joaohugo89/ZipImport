package com.example.ZipImport.infrastructure.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.ZipImport.infrastructure.persistence.entity.CertificationEntity;

public interface CertificationRepository extends JpaRepository<CertificationEntity, Long> {
    
}
