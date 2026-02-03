package com.example.ZipImport.dto;

public record ZipEntryDTO(
    String name,
    long size,
    boolean directory
) {}