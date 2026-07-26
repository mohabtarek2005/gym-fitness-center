/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gymfitnesscenter;
/**
 *
 * @author ehboi
 */
public class User {
    // Attributes
    
    private String name;
    private int ID;
    private String email;
    private String password;

    // Constructor
    public User(String name, int ID, String email, String password) {
        this.name = name;
        this.ID = ID;
        this.email = email;
        this.password = password;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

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

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    // Methods
    public void Login() {
        System.out.println("User logged in: " + email);
    }

    public void Register() {
        System.out.println("User registered: " + name);
    }

    public void Updateprofile() {
        System.out.println("Profile updated for user ID: " + ID);
    }
}


