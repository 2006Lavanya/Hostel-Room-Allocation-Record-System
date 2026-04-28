package com.hostel.model;

import jakarta.persistence.*;

@Entity
@Table(name = "fees")
public class Fee {

    @Id
    @Column(name = "fee_id")
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long feeId;

    private Long studentId;
    private double hostelRent;
    private double messFee;
    private double electricityBill;
    private double waterBill;
    private double maintenanceCharge;
    private double totalAmount;
    private double amountPaid;
    private String paymentStatus = "Pending";

    public Fee() {}

    public Long getFeeId()               { return feeId; }
    public Long getStudentId()           { return studentId; }
    public double getHostelRent()        { return hostelRent; }
    public double getMessFee()           { return messFee; }
    public double getElectricityBill()   { return electricityBill; }
    public double getWaterBill()         { return waterBill; }
    public double getMaintenanceCharge() { return maintenanceCharge; }
    public double getTotalAmount()       { return totalAmount; }
    public double getAmountPaid()        { return amountPaid; }
    public String getPaymentStatus()     { return paymentStatus; }

    public void setFeeId(Long v)               { this.feeId = v; }
    public void setStudentId(Long v)           { this.studentId = v; }
    public void setHostelRent(double v)        { this.hostelRent = v; }
    public void setMessFee(double v)           { this.messFee = v; }
    public void setElectricityBill(double v)   { this.electricityBill = v; }
    public void setWaterBill(double v)         { this.waterBill = v; }
    public void setMaintenanceCharge(double v) { this.maintenanceCharge = v; }
    public void setTotalAmount(double v)       { this.totalAmount = v; }
    public void setAmountPaid(double v)        { this.amountPaid = v; }
    public void setPaymentStatus(String v)     { this.paymentStatus = v; }
}
