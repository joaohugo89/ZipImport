package com.example.ZipImport.dto;

public record CertificationDTO(
    String name,
    String url,
    String authority,
    String startedOn,
    String finishedOn,
    String licenseNumber 
) {}
