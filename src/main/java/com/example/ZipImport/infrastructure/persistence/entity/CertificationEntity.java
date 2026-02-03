package com.example.ZipImport.infrastructure.persistence.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "certifications")
@Getter
@NoArgsConstructor
public class CertificationEntity {
    @Id
    @jakarta.persistence.GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String url;
    private String authority;
    private String startedOn;
    private String finishedOn;
    private String licenseNumber;

    public CertificationEntity(
        String name,
        String url,
        String authority,
        String startedOn,
        String finishedOn,
        String licenseNumber
    ) {
        this.name = name;
        this.url = url;
        this.authority = authority;
        this.startedOn = startedOn;
        this.finishedOn = finishedOn;
        this.licenseNumber = licenseNumber;
    }
}
