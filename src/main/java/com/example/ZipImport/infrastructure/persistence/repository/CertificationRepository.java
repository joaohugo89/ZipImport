package com.example.ZipImport.infrastructure.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import com.example.ZipImport.infrastructure.persistence.entity.CertificationEntity;

public interface CertificationRepository extends JpaRepository<CertificationEntity, Long> {
    @Modifying
    @Query("DELETE FROM CertificationEntity")
    void deleteAllCertifications();
}
