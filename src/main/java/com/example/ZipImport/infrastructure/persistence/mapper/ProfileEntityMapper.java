package com.example.ZipImport.infrastructure.persistence.mapper;

import com.example.ZipImport.domain.model.Profile;
import com.example.ZipImport.infrastructure.persistence.entity.ProfileEntity;

public class ProfileEntityMapper {

    public static ProfileEntity toEntity(Profile profile) {
        return new ProfileEntity(
            profile.getName(),
            profile.getLastName(),
            profile.getMaidenName(),
            profile.getAddress(),
            profile.getBirthDate(),
            profile.getHeadline(),
            profile.getSummary(),
            profile.getIndustry(),
            profile.getZipCode(),
            profile.getGeoLocation(),
            profile.getTwitterHandles(),
            profile.getWebsites(),
            profile.getInstantMessengers()
        );
    }
}
