package com.example.ZipImport.domain.service;

import java.util.List;

import com.example.ZipImport.domain.model.Experience;

public class LinkedinImportDomainService {

    public List<Experience> normalize(List<Experience> experiences) {
        return experiences.stream().distinct().toList();
    }
}