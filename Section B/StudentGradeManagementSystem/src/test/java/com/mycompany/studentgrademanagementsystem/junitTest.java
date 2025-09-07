/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.studentgrademanagementsystem;
 
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Mintirho
 */
public class junitTest {


    @Test
    public void testAverageCalculation() {
        int[] grades = {80, 90, 100};
        Student s = new Student("Alice", "S001", grades);
        assertEquals(90.0, s.getAverage(), 0.001);
    }

    @Test
    public void testLowestGrades() {
        int[] grades = {50, 60, 70};
        Student s = new Student("Bob", "S002", grades);
        assertEquals(60.0, s.getAverage(), 0.001);
    }

    @Test
    public void testTopStudentComparison() {
        int[] g1 = {70, 75, 80};
        int[] g2 = {90, 95, 100};

        Student s1 = new Student("Charlie", "S003", g1);
        Student s2 = new Student("Diana", "S004", g2);

        assertTrue(s2.getAverage() > s1.getAverage());
    }
}
