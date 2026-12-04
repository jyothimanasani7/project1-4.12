package com.parivahan.portal;

public class ParivahanRecord {
    private final String applicationId;
    private final String serviceType;
    private final String applicantName;
    private final String details;

    public ParivahanRecord(String applicationId, String serviceType, String applicantName, String details) {
        this.applicationId = applicationId;
        this.serviceType = serviceType;
        this.applicantName = applicantName;
        this.details = details;
    }

    public String getApplicationId() { return applicationId; }
    public String getServiceType() { return serviceType; }
    public String getApplicantName() { return applicantName; }
    public String getDetails() { return details; }
}
