package com.example.ZipImport.infrastructure.repository;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.example.ZipImport.domain.model.Experience;
import com.example.ZipImport.domain.repository.ExperienceRepository;

@Repository
public class ExperienceRepositoryImpl implements ExperienceRepository {

    @Override
    public void saveAll(List<Experience> experiences) {
        experiences.forEach(e ->
            System.out.println("Persisting: " + e.getRole())
        );
    }
}