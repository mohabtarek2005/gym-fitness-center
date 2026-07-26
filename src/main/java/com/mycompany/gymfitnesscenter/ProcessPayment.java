/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gymfitnesscenter;

/**
 *
 * @author ehboi
 */
public class ProcessPayment {
    // Attributes
    private int paymentID;
    private double amount;
    private String payDate;
    private String method;

    // Constructor
    public ProcessPayment(int paymentID, double amount, String payDate, String method) {
        this.paymentID = paymentID;
        this.amount = amount;
        this.payDate = payDate;
        this.method = method;
    }

    // Getters and Setters
    public int getPaymentID() {
        return paymentID;
    }

    public void setPaymentID(int paymentID) {
        this.paymentID = paymentID;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getPayDate() {
        return payDate;
    }

    public void setPayDate(String payDate) {
        this.payDate = payDate;
    }

    public String getMethod() {
        return method;
    }

    public void setMethod(String method) {
        this.method = method;
    }

    // Functional Method
    public void refundPayment() {
        System.out.println("Refund of $" + amount + " has been initiated using " + method);
    }
}
