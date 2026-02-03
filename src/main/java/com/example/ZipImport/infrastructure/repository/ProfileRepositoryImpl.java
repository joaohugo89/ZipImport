package com.example.ZipImport.infrastructure.repository;

import org.springframework.stereotype.Repository;

import com.example.ZipImport.domain.model.Profile;
import com.example.ZipImport.domain.repository.ProfileRepository;

@Repository
public class ProfileRepositoryImpl implements ProfileRepository{
    
    @Override
    public void saveAll(Profile profile) {
        System.out.println("Saving profile: " + profile.getName());
    }
}
