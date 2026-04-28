package com.hostel.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "students")
public class Student {

    @Id
    @Column(name = "student_id")
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long studentId;

    @NotBlank(message = "Name is required")
    private String name;

    private String fatherName;
    private String motherName;
    private String phoneNumber;
    private String email;

    @NotBlank(message = "Department is required")
    private String department;

    private int yearOfStudy;
    private String address;
    private String bloodGroup;

    public Student() {}

    public Student(Long studentId, String name, String fatherName, String motherName,
                   String phoneNumber, String email, String department,
                   int yearOfStudy, String address, String bloodGroup) {
        this.studentId = studentId;
        this.name = name;
        this.fatherName = fatherName;
        this.motherName = motherName;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.department = department;
        this.yearOfStudy = yearOfStudy;
        this.address = address;
        this.bloodGroup = bloodGroup;
    }

    public Long getStudentId()    { return studentId; }
    public String getName()       { return name; }
    public String getFatherName() { return fatherName; }
    public String getMotherName() { return motherName; }
    public String getPhoneNumber(){ return phoneNumber; }
    public String getEmail()      { return email; }
    public String getDepartment() { return department; }
    public int getYearOfStudy()   { return yearOfStudy; }
    public String getAddress()    { return address; }
    public String getBloodGroup() { return bloodGroup; }

    public void setStudentId(Long studentId)       { this.studentId = studentId; }
    public void setName(String name)               { this.name = name; }
    public void setFatherName(String fatherName)   { this.fatherName = fatherName; }
    public void setMotherName(String motherName)   { this.motherName = motherName; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
    public void setEmail(String email)             { this.email = email; }
    public void setDepartment(String department)   { this.department = department; }
    public void setYearOfStudy(int yearOfStudy)    { this.yearOfStudy = yearOfStudy; }
    public void setAddress(String address)         { this.address = address; }
    public void setBloodGroup(String bloodGroup)   { this.bloodGroup = bloodGroup; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private Long studentId;
        private String name, fatherName, motherName, phoneNumber, email, department, address, bloodGroup;
        private int yearOfStudy;

        public Builder studentId(Long v)     { this.studentId = v; return this; }
        public Builder name(String v)        { this.name = v; return this; }
        public Builder fatherName(String v)  { this.fatherName = v; return this; }
        public Builder motherName(String v)  { this.motherName = v; return this; }
        public Builder phoneNumber(String v) { this.phoneNumber = v; return this; }
        public Builder email(String v)       { this.email = v; return this; }
        public Builder department(String v)  { this.department = v; return this; }
        public Builder yearOfStudy(int v)    { this.yearOfStudy = v; return this; }
        public Builder address(String v)     { this.address = v; return this; }
        public Builder bloodGroup(String v)  { this.bloodGroup = v; return this; }

        public Student build() {
            return new Student(studentId, name, fatherName, motherName,
                    phoneNumber, email, department, yearOfStudy, address, bloodGroup);
        }
    }
}
