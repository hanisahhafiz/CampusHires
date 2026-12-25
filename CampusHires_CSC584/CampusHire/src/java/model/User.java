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

public class User {
    private String userId;
    private String fullName;
    private String email;
    private String password;
    private String role;
    private String matricStaffId;
    private String primarySkill;
    private Date registrationDate;
    private String accountStatus;

    public User() {
    }

    public User(String userId, String fullName, String email, String password, String role, String matricStaffId, String primarySkill, Date registrationDate, String accountStatus) {
        this.userId = userId;
        this.fullName = fullName;
        this.email = email;
        this.password = password;
        this.role = role;
        this.matricStaffId = matricStaffId;
        this.primarySkill = primarySkill;
        this.registrationDate = registrationDate;
        this.accountStatus = accountStatus;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getMatricStaffId() {
        return matricStaffId;
    }

    public void setMatricStaffId(String matricStaffId) {
        this.matricStaffId = matricStaffId;
    }

    public String getPrimarySkill() {
        return primarySkill;
    }

    public void setPrimarySkill(String primarySkill) {
        this.primarySkill = primarySkill;
    }

    public Date getRegistrationDate() {
        return registrationDate;
    }

    public void setRegistrationDate(Date registrationDate) {
        this.registrationDate = registrationDate;
    }

    public String getAccountStatus() {
        return accountStatus;
    }

    public void setAccountStatus(String accountStatus) {
        this.accountStatus = accountStatus;
    }
    
    
}
