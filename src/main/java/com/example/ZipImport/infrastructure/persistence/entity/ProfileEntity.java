package com.example.ZipImport.infrastructure.persistence.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "profiles")
@Getter
@NoArgsConstructor
public class ProfileEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String lastName;
    private String maidenName;
    private String address;
    private String birthDate;
    private String headline;

    @Column(columnDefinition = "TEXT")
    private String summary;

    private String industry;
    private String zipCode;
    private String geoLocation;
    private String twitterHandles;
    private String websites;
    private String instantMessengers;

    public ProfileEntity(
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
    ) {
        this.name = name;
        this.lastName = lastName;
        this.maidenName = maidenName;
        this.address = address;
        this.birthDate = birthDate;
        this.headline = headline;
        this.summary = summary;
        this.industry = industry;
        this.zipCode = zipCode;
        this.geoLocation = geoLocation;
        this.twitterHandles = twitterHandles;
        this.websites = websites;
        this.instantMessengers = instantMessengers;
    }
}
