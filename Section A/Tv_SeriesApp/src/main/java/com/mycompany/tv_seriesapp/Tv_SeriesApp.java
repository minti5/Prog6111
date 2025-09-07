/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tv_seriesapp;

import java.util.Scanner;

/**
 *
 * @author Mintirho
 */
public class Tv_SeriesApp {

  // Main.java
// This class runs the entire application and displays the main menu.
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Application loop
        while (true) {
            // Welcome screen
            System.out.println("LATEST SERIES - 2025");
            System.out.println("***********************************");
            System.out.print("Enter (1) to launch menu or any other key to exit: ");
            String input = scanner.nextLine();

            // Exit if user doesn't press 1
            if (!input.equals("1")) {
                Series.ExitSeriesApplication();
            }

            // Menu options
            System.out.println("\nPlease select one of the following menu items:");
            System.out.println("(1) Capture a new series.");
            System.out.println("(2) Search for a series.");
            System.out.println("(3) Update series age restriction.");
            System.out.println("(4) Delete a series.");
            System.out.println("(5) Print series report - 2025.");
            System.out.println("(6) Exit Application.");
            System.out.print("Enter choice: ");

            String choice = scanner.nextLine();

            // Handle menu selection
            switch (choice) {
                case "1":
                    Series.CaptureSeries();
                    break;
                case "2":
                    Series.SearchSeries();
                    break;
                case "3":
                    Series.UpdateSeries();
                    break;
                case "4":
                    Series.DeleteSeries();
                    break;
                case "5":
                    Series.SeriesReport();
                    break;
                case "6":
                    Series.ExitSeriesApplication();
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }
}

    

