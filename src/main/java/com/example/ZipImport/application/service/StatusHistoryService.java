package com.example.ZipImport.application.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.ZipImport.dto.StatusHistoryDTO;
import com.example.ZipImport.infrastructure.persistence.repository.StatusProfileRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class StatusHistoryService {

    private final StatusProfileRepository repository;

    public List<StatusHistoryDTO> getAll() {
        return repository.findAll()
            .stream()
            .map(e -> new StatusHistoryDTO(
                e.getStatus(),
                e.getExperiencesCount(),
                e.getCertificationsCount(),
                e.getImportedAt()
            ))
            .toList();
    }

    public StatusHistoryDTO getLast() {
        var e = repository.findTopByOrderByImportedAtDesc()
            .orElseThrow(() -> new RuntimeException("No imports found"));

        return new StatusHistoryDTO(
            e.getStatus(),
            e.getExperiencesCount(),
            e.getCertificationsCount(),
            e.getImportedAt()
        );
    }
}
