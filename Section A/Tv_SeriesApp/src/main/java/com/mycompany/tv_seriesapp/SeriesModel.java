/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tv_seriesapp;

/**
 *
 * @author Mintirho
 */
public class SeriesModel {
    // SeriesModel.java
// This class represents a single TV series object with its details.
    // Fields to store series information
    public String SeriesId;               // Unique ID for the series
    public String SeriesName;             // Name of the series
    public String SeriesAge;              // Age restriction
    public String SeriesNumberOfEpisodes; // Number of episodes
   
    // Constructor to initialize the series details
    public SeriesModel(String id, String name, String age, String episodes) {
        this.SeriesId = id;
        this.SeriesName = name;
        this.SeriesAge = age;
        this.SeriesNumberOfEpisodes = episodes;
   
    }
}


