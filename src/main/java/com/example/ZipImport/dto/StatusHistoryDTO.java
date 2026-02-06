package com.example.ZipImport.dto;

import java.time.LocalDateTime;

public record StatusHistoryDTO(
    String status,
    int experiencesCount,
    int certificationsCount,
    LocalDateTime importedAt
) {}
