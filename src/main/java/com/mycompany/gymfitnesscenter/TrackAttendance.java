package com.mycompany.gymfitnesscenter;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ehboi
 */
public class TrackAttendance {
    // Attributes
    private int attendanceID;
    private int classID;
    private int userID;
    private String attendanceStatus; // "Present" or "Absent"

    // Constructor
    public TrackAttendance(int attendanceID, int classID, int userID, String attendanceStatus) {
        this.attendanceID = attendanceID;
        this.classID = classID;
        this.userID = userID;
        this.attendanceStatus = attendanceStatus;
    }

    // Getters and Setters
    public int getAttendanceID() {
        return attendanceID;
    }

    public void setAttendanceID(int id) {
        this.attendanceID = id;
    }

    public int getClassID() {
        return classID;
    }

    public void setClassID(int classID) {
        this.classID = classID;
    }

    public int getUserID() {
        return userID;
    }

    public void setUserID(int userID) {
        this.userID = userID;
    }

    public String getAttendanceStatus() {
        return attendanceStatus;
    }

    public void setAttendanceStatus(String status) {
        this.attendanceStatus = status;
    }

    // Method to mark attendance
    public void markAttendance(int userID, String status) {
        this.userID = userID;
        this.attendanceStatus = status;
        System.out.println("Attendance marked: User " + userID + " - " + status);
    }
}

