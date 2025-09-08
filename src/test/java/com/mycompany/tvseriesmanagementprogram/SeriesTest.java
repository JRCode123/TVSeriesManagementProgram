/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.tvseriesmanagementprogram;



import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SeriesTest {

    private Series instance;

    @BeforeEach
    public void setUp() {
        instance = new Series();
    }

    @AfterEach
    public void tearDown() {
        instance = null;
    }

    @Test
    public void testAddSeries() {
        boolean added = instance.addSeries("S001", "Breaking Bad", "16", "62");
        assertTrue(added, "Series should be added successfully");
        assertEquals(1, instance.getSeriesCount(), "Count should be 1 after adding");
    }

    @Test
    public void testDuplicateSeries() {
        instance.addSeries("S001", "Friends", "13", "236");
        boolean added = instance.addSeries("S001", "Friends Again", "13", "10");
        assertFalse(added, "Duplicate ID should not be allowed");
        assertEquals(1, instance.getSeriesCount(), "Count should remain 1");
    }

    @Test
    public void testSearchSeries() {
        instance.addSeries("S002", "Game of Thrones", "18", "73");
        SeriesModel found = instance.searchSeriesById("S002");
        assertNotNull(found, "Series should be found");
        assertEquals("Game of Thrones", found.SeriesName);
    }

    @Test
    public void testUpdateSeries() {
        instance.addSeries("S003", "Stranger Things", "16", "34");
        boolean updated = instance.updateSeries("S003", "Stranger Things Updated", "15", "40");
        assertTrue(updated, "Update should succeed");

        SeriesModel result = instance.searchSeriesById("S003");
        assertEquals("Stranger Things Updated", result.SeriesName);
        assertEquals("15", result.SeriesAge);
        assertEquals("40", result.SeriesNumberOfEpisodes);
    }

    @Test
    public void testDeleteSeries() {
        instance.addSeries("S004", "The Office", "12", "201");
        boolean deleted = instance.deleteSeries("S004");
        assertTrue(deleted, "Delete should succeed");
        assertEquals(0, instance.getSeriesCount(), "Count should be 0 after deletion");
    }

    @Test
    public void testDeleteNonExistentSeries() {
        boolean deleted = instance.deleteSeries("S999");
        assertFalse(deleted, "Should not delete non-existent series");
    }

    @Test
    public void testInvalidAge() {
        boolean added = instance.addSeries("S005", "Invalid Show", "99", "10");
        assertFalse(added, "Invalid age restriction should not be allowed");
        assertEquals(0, instance.getSeriesCount(), "Count should still be 0");
    }
}
