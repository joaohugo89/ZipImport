package com.example.ZipImport.domain.repository;

import java.util.List;
import com.example.ZipImport.domain.model.Experience;

public interface ExperienceRepository {
    void saveAll(List<Experience> experiences);
}