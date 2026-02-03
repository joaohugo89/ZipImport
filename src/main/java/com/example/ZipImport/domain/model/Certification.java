package com.example.ZipImport.domain.model;

public class Certification {
    private final String name;
    private final String url;
    private final String authority;
    private final String startedOn;
    private final String finishedOn;
    private final String licenseNumber;
    
    public Certification(String name, String url, String authority, String startedOn, String finishedOn, String licenseNumber) {
        this.name = name;
        this.url = url;
        this.authority = authority;
        this.startedOn = startedOn;
        this.finishedOn = finishedOn;
        this.licenseNumber = licenseNumber;
    }

    public String getName() { return name; }
    public String getUrl() { return url; }
    public String getAuthority() { return authority; }
    public String getStartedOn() { return startedOn; }
    public String getFinishedOn() { return finishedOn; }
    public String getLicenseNumber() { return licenseNumber; }
}