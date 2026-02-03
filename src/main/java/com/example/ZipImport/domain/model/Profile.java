package com.example.ZipImport.domain.model;

public class Profile {

    private final String Name;
    private final String LastName;
    private final String MaidenName;
    private final String Address;
    private final String BirthDate;
    private final String Headline;
    private final String Summary;
    private final String Industry;
    private final String ZipCode;
    private final String GeoLocation;
    private final String TwitterHandles;
    private final String Websites;
    private final String InstantMessengers;

    public Profile(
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
        this.Name = name;
        this.LastName = lastName;
        this.MaidenName = maidenName;
        this.Address = address;
        this.BirthDate = birthDate;
        this.Headline = headline;
        this.Summary = summary;
        this.Industry = industry;
        this.ZipCode = zipCode;
        this.GeoLocation = geoLocation;
        this.TwitterHandles = twitterHandles;
        this.Websites = websites;
        this.InstantMessengers = instantMessengers;
    }

    public String getName() { return Name; }
    public String getLastName() { return LastName;}
    public String getMaidenName() { return MaidenName; }
    public String getAddress() { return Address; }
    public String getBirthDate() { return BirthDate; }
    public String getHeadline() { return Headline; }
    public String getSummary() { return Summary; }
    public String getIndustry() { return Industry; }
    public String getZipCode() { return ZipCode; }
    public String getGeoLocation() { return GeoLocation; }
    public String getTwitterHandles() { return TwitterHandles; }
    public String getWebsites() { return Websites; }
    public String getInstantMessengers() { return InstantMessengers; }
    
}
