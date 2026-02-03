package com.example.ZipImport.application.mapper;

import com.example.ZipImport.domain.model.Experience;
import com.example.ZipImport.domain.valueobject.Period;
import com.example.ZipImport.dto.ExperienceDTO;

public class ExperienceMapper {
    public static Experience toDomain(ExperienceDTO dto) {
        return new Experience(
            dto.company(),
            dto.role(),
            dto.description(),
            new Period(dto.startDate(), dto.endDate())
        );
    }
}
