package com.mycompany.gymfitnesscenter;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ehboi
 */
public class Admin {
    // Attributes
    private String name;
    private int ID;
    private String email;
    private String password;


    public Admin(String name, int ID, String email,String password) {
        this.name = name;
        this.ID = ID;
        this.email = email;
        this.password = password;
    }
    
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    // Constructor
    

    // Getters and Setters
    public int getID() {
        return ID;
    }

    public void setID(int id) {
        this.ID = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    // Method
    public void Refundpayment() {
        System.out.println("Refund payment processed by Admin ID: " + ID);
    }
}
