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

public class Payment {
    private String paymentId;
    private String applicationId;
    private Date completedDate;
    private double hoursLogged;
    private double hourlyRate;
    private double grossWage;
    private double platformFee;
    private double netPayable;
    private String paymentStatus;

    public Payment() {
    }

    public Payment(String paymentId, String applicationId, Date completedDate, double hoursLogged, double hourlyRate, double grossWage, double platformFee, double netPayable, String paymentStatus) {
        this.paymentId = paymentId;
        this.applicationId = applicationId;
        this.completedDate = completedDate;
        this.hoursLogged = hoursLogged;
        this.hourlyRate = hourlyRate;
        this.grossWage = grossWage;
        this.platformFee = platformFee;
        this.netPayable = netPayable;
        this.paymentStatus = paymentStatus;
    }

    public String getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(String paymentId) {
        this.paymentId = paymentId;
    }

    public String getApplicationId() {
        return applicationId;
    }

    public void setApplicationId(String applicationId) {
        this.applicationId = applicationId;
    }

    public Date getCompletedDate() {
        return completedDate;
    }

    public void setCompletedDate(Date completedDate) {
        this.completedDate = completedDate;
    }

    public double getHoursLogged() {
        return hoursLogged;
    }

    public void setHoursLogged(double hoursLogged) {
        this.hoursLogged = hoursLogged;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    public void setHourlyRate(double hourlyRate) {
        this.hourlyRate = hourlyRate;
    }

    public double getGrossWage() {
        return grossWage;
    }

    public void setGrossWage(double grossWage) {
        this.grossWage = grossWage;
    }

    public double getPlatformFee() {
        return platformFee;
    }

    public void setPlatformFee(double platformFee) {
        this.platformFee = platformFee;
    }

    public double getNetPayable() {
        return netPayable;
    }

    public void setNetPayable(double netPayable) {
        this.netPayable = netPayable;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }
    
    
}
