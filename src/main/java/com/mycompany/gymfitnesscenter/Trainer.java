package com.mycompany.gymfitnesscenter;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ehboi
 */

public class Trainer {
    // Attributes
    
    private String name;
    private int ID;
    private String password;

    // Constructor
    public Trainer(String name, int ID,String password) {
        this.name = name;
        this.ID = ID;
        this.password = password;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    // Getters and Setters
    public int getID() {
        return ID;
    }

    public void setID(int id) {
        this.ID = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

   

    // Methods
    public void assignClass() {
        System.out.println("Trainer " + name + " has been assigned a class.");
    }

    public void trackAttendance() {
        System.out.println("Trainer " + name + " is tracking attendance.");
    }
}
