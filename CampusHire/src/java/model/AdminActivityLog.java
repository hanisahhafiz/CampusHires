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
import java.sql.Timestamp;

public class AdminActivityLog {
    private int activityId;
    private String adminId;
    private Timestamp activityDate;
    private String activityDescription;

    public AdminActivityLog() {
    }

    public AdminActivityLog(int activityId, String adminId, Timestamp activityDate, String activityDescription) {
        this.activityId = activityId;
        this.adminId = adminId;
        this.activityDate = activityDate;
        this.activityDescription = activityDescription;
    }

    public int getActivityId() {
        return activityId;
    }

    public void setActivityId(int activityId) {
        this.activityId = activityId;
    }

    public String getAdminId() {
        return adminId;
    }

    public void setAdminId(String adminId) {
        this.adminId = adminId;
    }

    public Timestamp getActivityDate() {
        return activityDate;
    }

    public void setActivityDate(Timestamp activityDate) {
        this.activityDate = activityDate;
    }

    public String getActivityDescription() {
        return activityDescription;
    }

    public void setActivityDescription(String activityDescription) {
        this.activityDescription = activityDescription;
    }
    
    
}
