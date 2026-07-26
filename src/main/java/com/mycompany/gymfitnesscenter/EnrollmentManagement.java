/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gymfitnesscenter;

/**
 *
 * @author ehboi
 */
public class EnrollmentManagement {
    // Method to create a new membership
    public ManageMembership createMembership(int membershipID, String type, String startDate, String endDate, String status) {
        ManageMembership membership = new ManageMembership(membershipID, type, startDate, endDate, status);
        membership.Activatemembership();
        return membership;
    }

    // Method to update the status of an existing membership
    public void updateMembershipStatus(ManageMembership membership, String newStatus) {
        membership.setStatus(newStatus);
        System.out.println("Membership status updated to: " + newStatus);
    }
}
