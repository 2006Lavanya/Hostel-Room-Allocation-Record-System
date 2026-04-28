package com.hostel.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "admins")
public class Admin {

    @Id
    @Column(name = "admin_id")
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long adminId;

    @NotBlank(message = "Username is required")
    @Column(unique = true, nullable = false)
    private String username;

    @NotBlank(message = "Password is required")
    @Column(nullable = false)
    private String password;

    @NotBlank(message = "Full name is required")
    private String fullName;

    private String email;
    private String phoneNumber;
    private String role;
    private String department;
    private String dateCreated;
    private boolean isActive = true;

    public Admin() {}

    public Admin(Long adminId, String username, String password, String fullName,
                 String email, String phoneNumber, String role, String department,
                 String dateCreated, boolean isActive) {
        this.adminId = adminId;
        this.username = username;
        this.password = password;
        this.fullName = fullName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.role = role;
        this.department = department;
        this.dateCreated = dateCreated;
        this.isActive = isActive;
    }

    public Long getAdminId()      { return adminId; }
    public String getUsername()   { return username; }
    public String getPassword()   { return password; }
    public String getFullName()   { return fullName; }
    public String getEmail()      { return email; }
    public String getPhoneNumber(){ return phoneNumber; }
    public String getRole()       { return role; }
    public String getDepartment() { return department; }
    public String getDateCreated(){ return dateCreated; }
    public boolean isActive()     { return isActive; }

    public void setAdminId(Long adminId)          { this.adminId = adminId; }
    public void setUsername(String username)       { this.username = username; }
    public void setPassword(String password)       { this.password = password; }
    public void setFullName(String fullName)       { this.fullName = fullName; }
    public void setEmail(String email)             { this.email = email; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
    public void setRole(String role)               { this.role = role; }
    public void setDepartment(String department)   { this.department = department; }
    public void setDateCreated(String dateCreated) { this.dateCreated = dateCreated; }
    public void setActive(boolean active)          { this.isActive = active; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private Long adminId;
        private String username, password, fullName, email, phoneNumber, role, department, dateCreated;
        private boolean isActive = true;

        public Builder adminId(Long v)       { this.adminId = v; return this; }
        public Builder username(String v)    { this.username = v; return this; }
        public Builder password(String v)    { this.password = v; return this; }
        public Builder fullName(String v)    { this.fullName = v; return this; }
        public Builder email(String v)       { this.email = v; return this; }
        public Builder phoneNumber(String v) { this.phoneNumber = v; return this; }
        public Builder role(String v)        { this.role = v; return this; }
        public Builder department(String v)  { this.department = v; return this; }
        public Builder dateCreated(String v) { this.dateCreated = v; return this; }
        public Builder isActive(boolean v)   { this.isActive = v; return this; }

        public Admin build() {
            return new Admin(adminId, username, password, fullName, email,
                    phoneNumber, role, department, dateCreated, isActive);
        }
    }
}
