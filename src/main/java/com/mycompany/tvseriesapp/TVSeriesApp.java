/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tvseriesapp;
import javax.swing.*;
import java.util.ArrayList;
/**
 *
 * @author RC_Student_lab
 */
public class TVSeriesApp {

    // Series data model
    static class SeriesModel {
        String seriesId;
        String seriesName;
        int seriesAge;
        int seriesNumberOfEpisodes;

        public SeriesModel(String seriesId, String seriesName, int seriesAge, int seriesNumberOfEpisodes) {
            this.seriesId = seriesId;
            this.seriesName = seriesName;
            this.seriesAge = seriesAge;
            this.seriesNumberOfEpisodes = seriesNumberOfEpisodes;
        }
    }

    // Series management class
    static class Series {
        private ArrayList<SeriesModel> seriesList = new ArrayList<>();

        // 1. Capture new series
        public void captureSeries() {
            String id = JOptionPane.showInputDialog("Enter the series ID:");
            if (id == null) return;

            String name = JOptionPane.showInputDialog("Enter the series name:");
            if (name == null) return;

            int age = 0;
            boolean validAge = false;
            while (!validAge) {
                try {
                    String input = JOptionPane.showInputDialog("Enter the series age restriction (2-18):");
                    if (input == null) return;
                    age = Integer.parseInt(input);
                    if (age >= 2 && age <= 18) validAge = true;
                    else JOptionPane.showMessageDialog(null, "You have entered an incorrect series age!!! Please re-enter.");
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(null, "You must enter a number for age restriction!");
                }
            }

            int episodes = 0;
            try {
                String input = JOptionPane.showInputDialog("Enter the number of episodes for " + name + ":");
                if (input == null) return;
                episodes = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Invalid number of episodes! Defaulting to 0.");
            }

            seriesList.add(new SeriesModel(id, name, age, episodes));
            JOptionPane.showMessageDialog(null, "Series processed successfully!!!");

            promptReturnToMenu();
        }

        // 2. Search series
        public void searchSeries() {
            String id = JOptionPane.showInputDialog("Enter the series ID to search:");
            if (id == null) return;

            SeriesModel found = findSeriesById(id);
            if (found != null) {
                JOptionPane.showMessageDialog(null,
                        "SERIES ID: " + found.seriesId +
                        "\nSERIES NAME: " + found.seriesName +
                        "\nSERIES AGE RESTRICTION: " + found.seriesAge +
                        "\nNUMBER OF EPISODES: " + found.seriesNumberOfEpisodes);
            } else {
                JOptionPane.showMessageDialog(null, "Series with Series Id: " + id + " was not found!");
            }

            promptReturnToMenu();
        }

        // 3. Update series
        public void updateSeries() {
            String id = JOptionPane.showInputDialog("Enter the series ID to update:");
            if (id == null) return;

            SeriesModel found = findSeriesById(id);
            if (found != null) {
                String newName = JOptionPane.showInputDialog("Enter the series name:", found.seriesName);
                if (newName != null && !newName.trim().isEmpty()) found.seriesName = newName;

                boolean validAge = false;
                while (!validAge) {
                    try {
                        String input = JOptionPane.showInputDialog("Enter the age restriction:", found.seriesAge);
                        if (input == null) return;
                        int age = Integer.parseInt(input);
                        if (age >= 2 && age <= 18) {
                            found.seriesAge = age;
                            validAge = true;
                        } else {
                            JOptionPane.showMessageDialog(null, "You have entered an incorrect series age!!! Please re-enter.");
                        }
                    } catch (NumberFormatException e) {
                        JOptionPane.showMessageDialog(null, "You must enter a number for age restriction!");
                    }
                }

                try {
                    String input = JOptionPane.showInputDialog("Enter the number of episodes:", found.seriesNumberOfEpisodes);
                    if (input != null) found.seriesNumberOfEpisodes = Integer.parseInt(input);
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(null, "Invalid input! Episodes not updated.");
                }

                JOptionPane.showMessageDialog(null, "Series updated successfully!");
            } else {
                JOptionPane.showMessageDialog(null, "Series with Series Id: " + id + " not found!");
            }

            promptReturnToMenu();
        }

        // 4. Delete series
        public void deleteSeries() {
            String id = JOptionPane.showInputDialog("Enter the series ID to delete:");
            if (id == null) return;

            SeriesModel found = findSeriesById(id);
            if (found != null) {
                int confirm = JOptionPane.showConfirmDialog(null,
                        "Are you sure you want to delete series " + id + " from the system?",
                        "Confirm Delete", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    seriesList.remove(found);
                    JOptionPane.showMessageDialog(null, "Series with Series Id: " + id + " WAS deleted!");
                }
            } else {
                JOptionPane.showMessageDialog(null, "Series with Series Id: " + id + " not found!");
            }

            promptReturnToMenu();
        }

        // 5. Print report
        public void seriesReport() {
            if (seriesList.isEmpty()) {
                JOptionPane.showMessageDialog(null, "No series available to display.");
                promptReturnToMenu();
                return;
            }

            StringBuilder report = new StringBuilder();
            int count = 1;
            for (SeriesModel s : seriesList) {
                report.append("Series ").append(count++).append("\n")
                        .append("SERIES ID: ").append(s.seriesId).append("\n")
                        .append("SERIES NAME: ").append(s.seriesName).append("\n")
                        .append("SERIES AGE RESTRICTION: ").append(s.seriesAge).append("\n")
                        .append("NUMBER OF EPISODES: ").append(s.seriesNumberOfEpisodes).append("\n\n");
            }

            JOptionPane.showMessageDialog(null, report.toString());
            promptReturnToMenu();
        }

        // 6. Exit application
        public void exitSeriesApplication() {
            JOptionPane.showMessageDialog(null, "Exiting application. Goodbye!");
            System.exit(0);
        }

        // Helper: find series by ID
        private SeriesModel findSeriesById(String id) {
            for (SeriesModel s : seriesList) {
                if (s.seriesId.equalsIgnoreCase(id)) return s;
            }
            return null;
        }

        // Helper: return to menu prompt
        private void promptReturnToMenu() {
            String input = JOptionPane.showInputDialog("Enter (1) to launch menu or any other key to exit:");
            if (input == null || !input.equals("1")) exitSeriesApplication();
        }
    }

    // Main method
    public static void main(String[] args) {
        Series seriesManager = new Series();

        String launch = JOptionPane.showInputDialog(
                "LATEST SERIES - 2025\nEnter (1) to launch menu or any other key to exit:");
        if (launch == null || !launch.equals("1")) return;

        while (true) {
            String menu = "Please select one of the following menu items:\n"
                    + "1. Capture a new series\n"
                    + "2. Search for a series\n"
                    + "3. Update series age restriction\n"
                    + "4. Delete a series\n"
                    + "5. Print series report - 2025\n"
                    + "6. Exit Application\n";

            String choice = JOptionPane.showInputDialog(menu);
            if (choice == null) break;

            switch (choice) {
                case "1": seriesManager.captureSeries(); break;
                case "2": seriesManager.searchSeries(); break;
                case "3": seriesManager.updateSeries(); break;
                case "4": seriesManager.deleteSeries(); break;
                case "5": seriesManager.seriesReport(); break;
                case "6": seriesManager.exitSeriesApplication(); break;
                default: JOptionPane.showMessageDialog(null, "Invalid choice! Try again.");
            }
        }
    }}