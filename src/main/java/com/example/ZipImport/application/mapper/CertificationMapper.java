package com.example.ZipImport.application.mapper;

import com.example.ZipImport.domain.model.Certification;
import com.example.ZipImport.dto.CertificationDTO;

public class CertificationMapper {
    public static Certification toDomain(CertificationDTO dto) {
        return new Certification(
            dto.name(),
            dto.url(),
            dto.authority(),
            dto.startedOn(),
            dto.finishedOn(),
            dto.licenseNumber()
        );
    }
}
