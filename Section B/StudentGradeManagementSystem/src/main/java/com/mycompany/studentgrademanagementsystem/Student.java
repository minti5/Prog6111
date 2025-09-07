/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.studentgrademanagementsystem;

/**
 *
 * @author Mintirho
 */
    
public class Student extends person {
    // Student class inherits from Person
    private final int[] grades; // Array of grades
    private double average;

    // Constructor
    public Student(String name, String id, int[] grades) {
        super(name, id);
        this.grades = grades;
        calculateAverage(); // auto calculate
    }

    // Method to calculate average
    private void calculateAverage() {
        int sum = 0;
        for (int grade : grades) {
            sum += grade;
        }
        average = (double) sum / grades.length;
    }

    // Getters
    public double getAverage() {
        return average;
    }

    public int[] getGrades() {
        return grades;
    }

    // Report display
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.print("Grades: ");
        for (int grade : grades) {
            System.out.print(grade + " ");
        }
        System.out.println("\nAverage: " + average);
    }
}


