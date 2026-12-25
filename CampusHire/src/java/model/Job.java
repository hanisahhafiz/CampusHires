/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package model;

/**
 *
 * @author Hairil Hafiz
 */

import java.sql.Date;

public class Job {
    private String jobId;
    private String employerId;
    private String jobTitle;
    private String category;
    private String location;
    private Date workDate;
    private Date postingDate;
    private Date applicationDeadline;
    private int totalHours;
    private double hourlyRate;
    private int slotCapacity;
    private int slotsFilled;
    private String description;
    private String jobStatus;

    public Job() {
    }

    public Job(String jobId, String employerId, String jobTitle, String category, String location, Date workDate, Date postingDate, Date applicationDeadline, int totalHours, double hourlyRate, int slotCapacity, int slotsFilled, String description, String jobStatus) {
        this.jobId = jobId;
        this.employerId = employerId;
        this.jobTitle = jobTitle;
        this.category = category;
        this.location = location;
        this.workDate = workDate;
        this.postingDate = postingDate;
        this.applicationDeadline = applicationDeadline;
        this.totalHours = totalHours;
        this.hourlyRate = hourlyRate;
        this.slotCapacity = slotCapacity;
        this.slotsFilled = slotsFilled;
        this.description = description;
        this.jobStatus = jobStatus;
    }

    public String getJobId() {
        return jobId;
    }

    public void setJobId(String jobId) {
        this.jobId = jobId;
    }

    public String getEmployerId() {
        return employerId;
    }

    public void setEmployerId(String employerId) {
        this.employerId = employerId;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public void setJobTitle(String jobTitle) {
        this.jobTitle = jobTitle;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public Date getWorkDate() {
        return workDate;
    }

    public void setWorkDate(Date workDate) {
        this.workDate = workDate;
    }

    public Date getPostingDate() {
        return postingDate;
    }

    public void setPostingDate(Date postingDate) {
        this.postingDate = postingDate;
    }

    public Date getApplicationDeadline() {
        return applicationDeadline;
    }

    public void setApplicationDeadline(Date applicationDeadline) {
        this.applicationDeadline = applicationDeadline;
    }

    public int getTotalHours() {
        return totalHours;
    }

    public void setTotalHours(int totalHours) {
        this.totalHours = totalHours;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    public void setHourlyRate(double hourlyRate) {
        this.hourlyRate = hourlyRate;
    }

    public int getSlotCapacity() {
        return slotCapacity;
    }

    public void setSlotCapacity(int slotCapacity) {
        this.slotCapacity = slotCapacity;
    }

    public int getSlotsFilled() {
        return slotsFilled;
    }

    public void setSlotsFilled(int slotsFilled) {
        this.slotsFilled = slotsFilled;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getJobStatus() {
        return jobStatus;
    }

    public void setJobStatus(String jobStatus) {
        this.jobStatus = jobStatus;
    }
    
    
}
