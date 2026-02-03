package com.example.ZipImport.domain.repository;

import java.util.List;
import com.example.ZipImport.domain.model.Certification;

public interface CertificationRepository {
    void saveAll(List<Certification> certifications);
}
