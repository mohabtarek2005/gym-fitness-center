package com.mycompany.gymfitnesscenter;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ehboi
 */
public class ManageMembership {
    // Attributes
    private int membershipID;
    private String type;
    private String startDate;
    private String endDate;
    private String status;

    // Constructor
    public ManageMembership(int membershipID, String type, String startDate, String endDate, String status) {
        this.membershipID = membershipID;
        this.type = type;
        this.startDate = startDate;
        this.endDate = endDate;
        this.status = status;
    }

    // Getters and Setters
    public int getMembershipID() {
        return membershipID;
    }

    public void setMembershipID(int id) {
        this.membershipID = id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getStartdate() {
        return startDate;
    }

    public void setStartdate(String date) {
        this.startDate = date;
    }

    public String getEnddate() {
        return endDate;
    }

    public void setEnddate(String date) {
        this.endDate = date;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    // Membership control methods
    public void Activatemembership() {
        this.status = "Active";
        System.out.println("Membership ID " + membershipID + " activated.");
    }

    public void Renewmembership() {
        this.status = "Renewed";
        System.out.println("Membership ID " + membershipID + " renewed.");
    }

    public void Cancelmembership() {
        this.status = "Cancelled";
        System.out.println("Membership ID " + membershipID + " cancelled.");
    }
}
