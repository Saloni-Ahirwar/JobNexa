package com.ownproject.jobportal.entity;

public interface IRecruiterJobs {
    Long getTotalCandidates();
    int getJob_post_id();
    String getjob_title();
    int getLocationId();
    String getCity();
    String getState();
    String getCountry();
    int getCompanyId();
    String getName();
}
