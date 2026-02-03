package com.example.ZipImport.infrastructure.repository;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.example.ZipImport.domain.model.Certification;
import com.example.ZipImport.domain.repository.CertificationRepository;

@Repository
public class CertificationRepositoryImpl implements CertificationRepository {

    @Override
    public void saveAll(List<Certification> certifications) {
        certifications.forEach(c ->
            System.out.println("Persisting: " + c.getName())
        );
    }
    
}
