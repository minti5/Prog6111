/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tv_seriesapp;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;

/**
 *
 * @author Mintirho
 */

 public class Junit_test {

    private final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();



    // --- Test SeriesModel ---
    @Test
    void testSeriesModelStoresData() {
        SeriesModel model = new SeriesModel("1", "Breaking Bad", "18", "62");

        assertEquals("1", model.SeriesId);
        assertEquals("Breaking Bad", model.SeriesName);
        assertEquals("18", model.SeriesAge);
        assertEquals("62", model.SeriesNumberOfEpisodes);
    }

    // --- Test CaptureSeries ---
    @Test
    void testCaptureSeries() {
        String input = "1\nBreaking Bad\n18\n62\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));

        Series.CaptureSeries();

        String consoleOutput = outputStream.toString();
        assertTrue(consoleOutput.contains("Series processed successfully"));
    }

    // --- Test SearchSeries ---
    @Test
    void testSearchSeriesFound() {
        SeriesModel s = new SeriesModel("2", "Better Call Saul", "16", "63");
        Testhelper.addSeriesDirect(s);

        String input = "2\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));

        Series.SearchSeries();
        String consoleOutput = outputStream.toString();

        assertTrue(consoleOutput.contains("Series Found"));
        assertTrue(consoleOutput.contains("Better Call Saul"));
    }

    @Test
    void testSearchSeriesNotFound() {
        String input = "999\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));

        Series.SearchSeries();
        String consoleOutput = outputStream.toString();

        assertTrue(consoleOutput.contains("No series data could be found"));
    }

    // --- Test UpdateSeries ---
    @Test
    void testUpdateSeries() {
        SeriesModel s = new SeriesModel("3", "Old Title", "15", "20");
        Testhelper.addSeriesDirect(s);

        String input = "3\nNew Title\n16\n25\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));

        Series.UpdateSeries();
        String consoleOutput = outputStream.toString();

        assertTrue(consoleOutput.contains("Series updated successfully"));
    }

    // --- Test DeleteSeries ---
    @Test
    void testDeleteSeries() {
        SeriesModel s = new SeriesModel("4", "Delete Me", "12", "10");
        Testhelper.addSeriesDirect(s);

        String input = "4\ny\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));

        Series.DeleteSeries();
        String consoleOutput = outputStream.toString();

        assertTrue(consoleOutput.contains("WAS deleted"));
    }

    @Test
    void testDeleteSeriesNotFound() {
        String input = "888\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));

        Series.DeleteSeries();
        String consoleOutput = outputStream.toString();

        assertTrue(consoleOutput.contains("Series not found"));
    }

    // --- Test Report ---
    @Test
    void testSeriesReport() {
        SeriesModel s = new SeriesModel("5", "Report Test", "14", "12");
        Testhelper.addSeriesDirect(s);

        Series.SeriesReport();
        String consoleOutput = outputStream.toString();

        assertTrue(consoleOutput.contains("TV SERIES REPORT"));
        assertTrue(consoleOutput.contains("Report Test"));
    }
}
