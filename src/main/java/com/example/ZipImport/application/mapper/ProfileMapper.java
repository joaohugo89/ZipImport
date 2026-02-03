package com.example.ZipImport.application.mapper;

import com.example.ZipImport.domain.model.Profile;
import com.example.ZipImport.dto.ProfileDTO;

public class ProfileMapper {
    public static Profile toDomain(ProfileDTO dto) {
        return new Profile(
            dto.name(),
            dto.lastName(),
            dto.maidenName(),
            dto.address(),
            dto.birthDate(),
            dto.headline(),
            dto.summary(),
            dto.industry(),
            dto.zipCode(),
            dto.geoLocation(),
            dto.twitterHandles(),
            dto.websites(),
            dto.instantMessengers()
        );
    }
}
