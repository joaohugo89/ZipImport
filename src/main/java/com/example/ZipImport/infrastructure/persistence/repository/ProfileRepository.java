package com.example.ZipImport.infrastructure.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.ZipImport.infrastructure.persistence.entity.ProfileEntity;

public interface ProfileRepository extends JpaRepository<ProfileEntity, Long> {
    
}
