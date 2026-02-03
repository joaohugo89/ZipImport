package com.example.ZipImport.infrastructure.persistence.mapper;

import com.example.ZipImport.domain.model.Experience;
import com.example.ZipImport.infrastructure.persistence.entity.ExperienceEntity;

public class ExperienceEntityMapper {

    public static ExperienceEntity toEntity(Experience exp) {
        return new ExperienceEntity(
            exp.getCompany(),
            exp.getRole(),
            exp.getDescription(),
            exp.getPeriod()
        );
    }
}
