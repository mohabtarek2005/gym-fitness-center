/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gymfitnesscenter;

/**
 *
 * @author ehboi
 */
public class TrainerAssignments {
    // Attributes
    private int planID;
    private String goal;
    private String exercise;
    private String duration;

    // Constructor
    public TrainerAssignments(int planID, String goal, String exercise, String duration) {
        this.planID = planID;
        this.goal = goal;
        this.exercise = exercise;
        this.duration = duration;
    }

    // Getters and Setters
    public int getPlanID() {
        return planID;
    }

    public void setPlanID(int planID) {
        this.planID = planID;
    }

    public String getGoal() {
        return goal;
    }

    public void setGoal(String goal) {
        this.goal = goal;
    }

    public String getExercise() {
        return exercise;
    }

    public void setExercise(String exercise) {
        this.exercise = exercise;
    }

    public String getDuration() {
        return duration;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }

    // Functional Method
    public void updateWorkoutPlan(String goal) {
        this.goal = goal;
        System.out.println("Workout plan goal updated to: " + goal);
    }
}
