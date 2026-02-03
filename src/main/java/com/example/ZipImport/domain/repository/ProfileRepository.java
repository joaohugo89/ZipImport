package com.example.ZipImport.domain.repository;

import com.example.ZipImport.domain.model.Profile;

public interface ProfileRepository {
    void saveAll(Profile profile);
}
