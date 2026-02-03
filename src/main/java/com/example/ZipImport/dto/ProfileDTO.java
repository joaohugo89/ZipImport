package com.example.ZipImport.dto;

public record ProfileDTO(
    String name,
    String lastName,
    String maidenName,
    String address,
    String birthDate,
    String headline,
    String summary,
    String industry,
    String zipCode,
    String geoLocation,
    String twitterHandles,
    String websites,
    String instantMessengers
) {}
