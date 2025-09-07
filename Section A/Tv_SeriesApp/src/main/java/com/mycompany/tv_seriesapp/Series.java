/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tv_seriesapp;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author Mintirho
 */
public class Series {
   // Series.java
// This class contains all the working methods for managing TV series.
    // A list to store all the series captured in memory
    private static ArrayList<SeriesModel> seriesList = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    // (1) Capture a new series
    public static void CaptureSeries() {
        System.out.print("Enter the series id: ");
        String id = scanner.nextLine();

        // Prevent duplicate IDs
        for (SeriesModel s : seriesList) {
            if (s.SeriesId.equals(id)) {
                System.out.println("\nA series with this ID already exists. Capture cancelled!\n");
                return;
            }
        }

        System.out.print("Enter the series name: ");
        String name = scanner.nextLine();

        // Validate age restriction (must be number between 2–18)
        String age;
        while (true) {
            System.out.print("Enter the series age restriction: ");
            age = scanner.nextLine();
            try {
                int ageNum = Integer.parseInt(age);
                if (ageNum >= 2 && ageNum <= 18) {
                    break;
                } else {
                    System.out.println("Invalid age! Must be between 2 and 18.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number.");
            }
        }

        System.out.print("Enter the number of episodes: ");
        String episodes = scanner.nextLine();

        // Add the new series to the list
        seriesList.add(new SeriesModel(id, name, age, episodes));
        System.out.println("\nSeries processed successfully!!!\n");
    }

    // (2) Search for a series
    public static void SearchSeries() {
        System.out.print("Enter the series id to search: ");
        String id = scanner.nextLine();

        // Loop through list to find the series
        for (SeriesModel s : seriesList) {
            if (s.SeriesId.equals(id)) {
                System.out.println("\nSeries Found:");
                System.out.println("ID: " + s.SeriesId);
                System.out.println("Name: " + s.SeriesName);
                System.out.println("Age Restriction: " + s.SeriesAge);
                System.out.println("Number of Episodes: " + s.SeriesNumberOfEpisodes);
                return;
            }
        }
        // If not found
        System.out.println("\nNo series data could be found!\n");
    }

    // (3) Update a series
    public static void UpdateSeries() {
        System.out.print("Enter the series id to update: ");
        String id = scanner.nextLine();

        for (SeriesModel s : seriesList) {
            if (s.SeriesId.equals(id)) {
                // Prompt for new details
                System.out.print("Enter the new series name: ");
                s.SeriesName = scanner.nextLine();

                // Validate new age
                String age;
                while (true) {
                    System.out.print("Enter the new age restriction: ");
                    age = scanner.nextLine();
                    try {
                        int ageNum = Integer.parseInt(age);
                        if (ageNum >= 2 && ageNum <= 18) {
                            s.SeriesAge = age;
                            break;
                        } else {
                            System.out.println("Invalid age! Must be between 2 and 18.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid input! Please enter a number.");
                    }
                }

                System.out.print("Enter the new number of episodes: ");
                s.SeriesNumberOfEpisodes = scanner.nextLine();

                System.out.println("\nSeries updated successfully!\n");
                return;
            }
        }
        System.out.println("\nSeries not found!\n");
    }

    // (4) Delete a series
    public static void DeleteSeries() {
        System.out.print("Enter the series id to delete: ");
        String id = scanner.nextLine();

        for (SeriesModel s : seriesList) {
            if (s.SeriesId.equals(id)) {
                System.out.print("Are you sure you want to delete series " + id + "? Yes (y) to delete: ");
                String confirm = scanner.nextLine();
                if (confirm.equalsIgnoreCase("y")) {
                    seriesList.remove(s);
                    System.out.println("\nSeries with Series Id: " + id + " WAS deleted!\n");
                } else {
                    System.out.println("\nDelete cancelled.\n");
                }
                return;
            }
        }
        System.out.println("\nSeries not found!\n");
    }

    // (5) Print Series Report
    public static void SeriesReport() {
        if (seriesList.isEmpty()) {
            System.out.println("\nNo series have been captured yet!\n");
            return;
        }

        System.out.println("\n=====================================");
        System.out.println("        TV SERIES REPORT");
        System.out.println("=====================================");

        // Loop through all captured series
        for (SeriesModel s : seriesList) {
            System.out.println("Series ID: " + s.SeriesId);
            System.out.println("Series Name: " + s.SeriesName);
            System.out.println("Age Restriction: " + s.SeriesAge);
            System.out.println("Number of Episodes: " + s.SeriesNumberOfEpisodes);
            System.out.println("-------------------------------------");
        }

        // Show total number of series captured
        System.out.println("Total Series Captured: " + seriesList.size());
        System.out.println("=====================================\n");
    }

    // (6) Exit Application
    public static void ExitSeriesApplication() {
        System.out.println("\nThank you for using the application. Goodbye!");
        System.exit(0); // Terminates program
    }
}
 

