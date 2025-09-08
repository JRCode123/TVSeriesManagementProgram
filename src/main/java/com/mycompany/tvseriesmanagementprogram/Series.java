/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tvseriesmanagementprogram;

import java.util.ArrayList;
import java.util.Scanner;

public class Series {

   
    // Instance variables
   
    private ArrayList<SeriesModel> seriesList = new ArrayList<>();  // Stores series objects
    private Scanner scanner = new Scanner(System.in);               // For console input

        // Application entry point
        public static void main(String[] args) {
        Series app = new Series();
        app.runApplication(); // Launch the application
    }

    /**
     * Runs the interactive menu-based application.
     * Keeps looping until the user chooses to exit.
     */
    public void runApplication() {
        if (displayWelcomeMessage()) {
            int choice;
            do {
                displayMenu(); // Show menu options
                System.out.print("Enter your choice (1-6): ");

                // Validate numeric input
                while (!scanner.hasNextInt()) {
                    System.out.println("Invalid input! Please enter a number between 1-6.");
                    scanner.next();
                }

                choice = scanner.nextInt();
                scanner.nextLine(); // Consume newline

                // Handle user choice
                switch (choice) {
                    case 1 -> CaptureSeries();
                    case 2 -> SearchSeries();
                    case 3 -> UpdateSeries();
                    case 4 -> DeleteSeries();
                    case 5 -> SeriesReport();
                    case 6 -> ExitSeriesApplication();
                    default -> System.out.println("Invalid choice! Please enter a number between 1-6.");
                }
                System.out.println(); // Add spacing for readability
            } while (choice != 6);
        }
    }

    /**
     * Displays the welcome screen when the application starts.
     * @return true if the user wants to launch the menu, false otherwise.
     */
    private boolean displayWelcomeMessage() {
        System.out.println("LATEST SERIES - 2025");
        System.out.println("************************************");
        System.out.print("Enter (1) to launch menu or any other key to exit: ");

        String input = scanner.nextLine();
        if (input.equals("1")) {
            System.out.println();
            return true;
        } else {
            System.out.println("Exiting application. Goodbye!");
            return false;
        }
    }

    /**
     * Displays the main menu with options 1–6.
     */
    private void displayMenu() {
        System.out.println("Please select one of the following menu items:");
        System.out.println("(1) Capture a new series");
        System.out.println("(2) Search for a series");
        System.out.println("(3) Update series details");
        System.out.println("(4) Delete a series");
        System.out.println("(5) View series report");
        System.out.println("(6) Exit application");
    }

    /**
     * Console method to capture a new series.
     * Uses addSeries() helper method internally.
     */
    public void CaptureSeries() {
        System.out.println("CAPTURE A NEW SERIES");
        System.out.println("*************************");

        System.out.print("Enter the series id: ");
        String id = scanner.nextLine();

        System.out.print("Enter the series name: ");
        String name = scanner.nextLine();

        // Validate age restriction
        String age;
        while (true) {
            System.out.print("Enter the series age restriction: ");
            age = scanner.nextLine();
            if (isValidAge(age)) break;
            System.out.println("Invalid age restriction! Please enter a number between 2-18.");
        }

        System.out.print("Enter the number of episodes: ");
        String episodes = scanner.nextLine();

        // Call helper method
        boolean added = addSeries(id, name, age, episodes);
        if (added) {
            System.out.println("Series processed successfully!!!");
        } else {
            System.out.println("Error: Series with this ID already exists!");
        }
    }

    /**
     * Console method to search for a series by ID.
     */
    public void SearchSeries() {
        System.out.print("Enter the series id to search: ");
        String id = scanner.nextLine();

        SeriesModel found = searchSeriesById(id);
        if (found != null) {
            System.out.println("----------------------------------------------");
            System.out.println("SERIES ID: " + found.Seriesid);
            System.out.println("SERIES NAME: " + found.SeriesName);
            System.out.println("SERIES AGE RESTRICTION: " + found.SeriesAge);
            System.out.println("SERIES NUMBER OF EPISODES: " + found.SeriesNumberOfEpisodes);
            System.out.println("----------------------------------------------");
        } else {
            System.out.println("No series found with id: " + id);
        }
    }

    /**
     * Console method to update an existing series.
     */
    public void UpdateSeries() {
        System.out.println("Update series details");
        System.out.print("Enter the series id: ");
        String id = scanner.nextLine();

        SeriesModel seriesToUpdate = searchSeriesById(id);
        if (seriesToUpdate == null) {
            System.out.println("No series found with id: " + id);
            return;
        }

        // Prompt for new details
        System.out.print("Enter the new series name (leave blank to keep): ");
        String newName = scanner.nextLine();

        System.out.print("Enter the new series age restriction (leave blank to keep): ");
        String newAge = scanner.nextLine();

        System.out.print("Enter the new number of episodes (leave blank to keep): ");
        String newEpisodes = scanner.nextLine();

        // Use helper method for update
        boolean updated = updateSeries(id,
                newName.isEmpty() ? seriesToUpdate.SeriesName : newName,
                newAge.isEmpty() ? seriesToUpdate.SeriesAge : newAge,
                newEpisodes.isEmpty() ? seriesToUpdate.SeriesNumberOfEpisodes : newEpisodes
        );

        if (updated) {
            System.out.println("Series details successfully updated!");
        } else {
            System.out.println("Update failed!");
        }
    }

    /**
     * Console method to delete a series by ID.
     */
    public void DeleteSeries() {
        System.out.print("Enter the series id: ");
        String id = scanner.nextLine();

        boolean deleted = deleteSeries(id);
        if (deleted) {
            System.out.println("Series successfully deleted!");
        } else {
            System.out.println("No series found with id: " + id);
        }
    }

    /**
     * Console method to display a report of all series.
     */
    public void SeriesReport() {
        if (seriesList.isEmpty()) {
            System.out.println("No series available.");
            return;
        }

        System.out.println("SERIES REPORT");
        for (SeriesModel series : seriesList) {
            String name = series.SeriesName.length() > 10
                    ? series.SeriesName.substring(0, 7) + "..."
                    : series.SeriesName;
            System.out.println("SERIES ID: " + series.Seriesid);
            System.out.println("SERIES NAME: " + name);
            System.out.println("SERIES AGE RESTRICTION: " + series.SeriesAge);
            System.out.println("NUMBER OF EPISODES: " + series.SeriesNumberOfEpisodes);
            System.out.println("--------------------------------------------------");
        }
        System.out.println("Total series: " + seriesList.size());
    }

    /**
     * Console method to exit the application.
     */
    public void ExitSeriesApplication() {
        System.out.println("Thank you for using the TV Series Management System!");
        System.out.println("Goodbye!");
    }

    
    // Helper methods (used in tests and console methods)
    
        public boolean addSeries(String id, String name, String age, String episodes) {
        if (findSeriesById(id) != null) return false;   // Prevent duplicates
        if (!isValidAge(age)) return false;             // Validate age restriction
        seriesList.add(new SeriesModel(id, name, age, episodes));
        return true;
    }

    /**
     * Searches for a series by ID.
     * @return SeriesModel if found, null otherwise
     */
    public SeriesModel searchSeriesById(String id) {
        return findSeriesById(id);
    }

    /**
     * Updates series details.
     * @return true if updated, false otherwise
     */
    public boolean updateSeries(String id, String name, String age, String episodes) {
        SeriesModel series = findSeriesById(id);
        if (series == null) return false;
        if (!isValidAge(age)) return false;

        series.SeriesName = name;
        series.SeriesAge = age;
        series.SeriesNumberOfEpisodes = episodes;
        return true;
    }

    /**
     * Deletes a series by ID.
     * @return true if deleted, false otherwise
     */
    public boolean deleteSeries(String id) {
        SeriesModel series = findSeriesById(id);
        if (series == null) return false;
        seriesList.remove(series);
        return true;
    }

    /**
     * @return total number of series stored
     */
    public int getSeriesCount() {
        return seriesList.size();
    }

    /**
     * Internal helper to find a series by its ID.
     */
    private SeriesModel findSeriesById(String id) {
        for (SeriesModel series : seriesList) {
            if (series.Seriesid.equals(id)) {
                return series;
            }
        }
        return null;
    }

    /**
     * Validates if the age restriction is a number between 2 and 18.
     */
    private boolean isValidAge(String age) {
        try {
            int ageValue = Integer.parseInt(age);
            return ageValue >= 2 && ageValue <= 18;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}

