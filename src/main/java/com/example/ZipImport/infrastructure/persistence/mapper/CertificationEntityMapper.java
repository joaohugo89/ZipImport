package com.example.ZipImport.infrastructure.persistence.mapper;

import com.example.ZipImport.domain.model.Certification;
import com.example.ZipImport.infrastructure.persistence.entity.CertificationEntity;

public class CertificationEntityMapper {
    
    public static CertificationEntity toEntity(Certification entity) {
        return new CertificationEntity(
            entity.getName(),
            entity.getUrl(),
            entity.getAuthority(),
            entity.getStartedOn(),
            entity.getFinishedOn(),
            entity.getLicenseNumber()
        );
    }
}