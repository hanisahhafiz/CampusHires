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

public class Application {
    private String applicationId;
    private String jobId;
    private String studentId;
    private Date appliedDate;
    private String applicantNote;
    private String applicationStatus;

    public Application() {
    }

    public Application(String applicationId, String jobId, String studentId, Date appliedDate, String applicantNote, String applicationStatus) {
        this.applicationId = applicationId;
        this.jobId = jobId;
        this.studentId = studentId;
        this.appliedDate = appliedDate;
        this.applicantNote = applicantNote;
        this.applicationStatus = applicationStatus;
    }

    public String getApplicationId() {
        return applicationId;
    }

    public void setApplicationId(String applicationId) {
        this.applicationId = applicationId;
    }

    public String getJobId() {
        return jobId;
    }

    public void setJobId(String jobId) {
        this.jobId = jobId;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public Date getAppliedDate() {
        return appliedDate;
    }

    public void setAppliedDate(Date appliedDate) {
        this.appliedDate = appliedDate;
    }

    public String getApplicantNote() {
        return applicantNote;
    }

    public void setApplicantNote(String applicantNote) {
        this.applicantNote = applicantNote;
    }

    public String getApplicationStatus() {
        return applicationStatus;
    }

    public void setApplicationStatus(String applicationStatus) {
        this.applicationStatus = applicationStatus;
    }
    
    
}
