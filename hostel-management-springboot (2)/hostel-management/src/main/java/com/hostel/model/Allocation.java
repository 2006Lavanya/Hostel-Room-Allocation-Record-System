package com.hostel.model;

import jakarta.persistence.*;

@Entity
@Table(name = "allocations")
public class Allocation {

    @Id
    @Column(name = "allocation_id")
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long allocationId;

    private Long studentId;
    private int roomNumber;
    private String allocationDate;
    private String vacateDate;
    private String academicYear;
    private String semester;
    private double feesPaid = 0.0;
    private double pendingFees = 0.0;
    private String allocationStatus = "Active";

    public Allocation() {}

    public Allocation(Long allocationId, Long studentId, int roomNumber,
                      String allocationDate, String vacateDate, String academicYear,
                      String semester, double feesPaid, double pendingFees,
                      String allocationStatus) {
        this.allocationId = allocationId;
        this.studentId = studentId;
        this.roomNumber = roomNumber;
        this.allocationDate = allocationDate;
        this.vacateDate = vacateDate;
        this.academicYear = academicYear;
        this.semester = semester;
        this.feesPaid = feesPaid;
        this.pendingFees = pendingFees;
        this.allocationStatus = allocationStatus;
    }

    public Long getAllocationId()       { return allocationId; }
    public Long getStudentId()          { return studentId; }
    public int getRoomNumber()          { return roomNumber; }
    public String getAllocationDate()   { return allocationDate; }
    public String getVacateDate()       { return vacateDate; }
    public String getAcademicYear()     { return academicYear; }
    public String getSemester()         { return semester; }
    public double getFeesPaid()         { return feesPaid; }
    public double getPendingFees()      { return pendingFees; }
    public String getAllocationStatus() { return allocationStatus; }

    public void setAllocationId(Long v)        { this.allocationId = v; }
    public void setStudentId(Long v)           { this.studentId = v; }
    public void setRoomNumber(int v)           { this.roomNumber = v; }
    public void setAllocationDate(String v)    { this.allocationDate = v; }
    public void setVacateDate(String v)        { this.vacateDate = v; }
    public void setAcademicYear(String v)      { this.academicYear = v; }
    public void setSemester(String v)          { this.semester = v; }
    public void setFeesPaid(double v)          { this.feesPaid = v; }
    public void setPendingFees(double v)       { this.pendingFees = v; }
    public void setAllocationStatus(String v)  { this.allocationStatus = v; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private Long allocationId;
        private Long studentId;
        private int roomNumber;
        private String allocationDate, vacateDate, academicYear, semester;
        private double feesPaid = 0.0;
        private double pendingFees = 0.0;
        private String allocationStatus = "Active";

        public Builder allocationId(Long v)       { this.allocationId = v; return this; }
        public Builder studentId(Long v)          { this.studentId = v; return this; }
        public Builder roomNumber(int v)          { this.roomNumber = v; return this; }
        public Builder allocationDate(String v)   { this.allocationDate = v; return this; }
        public Builder vacateDate(String v)       { this.vacateDate = v; return this; }
        public Builder academicYear(String v)     { this.academicYear = v; return this; }
        public Builder semester(String v)         { this.semester = v; return this; }
        public Builder feesPaid(double v)         { this.feesPaid = v; return this; }
        public Builder pendingFees(double v)      { this.pendingFees = v; return this; }
        public Builder allocationStatus(String v) { this.allocationStatus = v; return this; }

        public Allocation build() {
            return new Allocation(allocationId, studentId, roomNumber, allocationDate,
                    vacateDate, academicYear, semester, feesPaid, pendingFees, allocationStatus);
        }
    }
}
