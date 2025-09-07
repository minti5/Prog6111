/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.studentgrademanagementsystem;

import java.util.Scanner;

/**
 *
 * @author Mintirho
 */
public class StudentGradeManagementSystem {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Create an array of students
        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine(); // consume newline

        Student[] students = new Student[n];

        // Input students
        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for Student " + (i + 1));
            System.out.print("Name: ");
            String name = sc.nextLine();
            System.out.print("ID: ");
            String id = sc.nextLine();

            System.out.print("Enter number of subjects: ");
            int subjects = sc.nextInt();
            int[] grades = new int[subjects];

            for (int j = 0; j < subjects; j++) {
                System.out.print("Grade for subject " + (j + 1) + ": ");
                grades[j] = sc.nextInt();
            }
            sc.nextLine(); // consume newline

            // Create Student object
            students[i] = new Student(name, id, grades);
        }

        // Generate Report
        System.out.println("\n=== Student Report ===");
        double classTotal = 0;
        Student topStudent = students[0];
        Student lowStudent = students[0];

        for (Student s : students) {
            s.displayInfo();
            classTotal += s.getAverage();

            if (s.getAverage() > topStudent.getAverage()) {
                topStudent = s;
            }
            if (s.getAverage() < lowStudent.getAverage()) {
                lowStudent = s;
            }
            System.out.println("----------------------");
        }

        double classAverage = classTotal / students.length;

        System.out.println("Class Average: " + classAverage);
        System.out.println("Top Student: " + topStudent.getName() + " (" + topStudent.getAverage() + ")");
        System.out.println("Lowest Student: " + lowStudent.getName() + " (" + lowStudent.getAverage() + ")");
    }
}

    

