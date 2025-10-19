package com.kevin.logs;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

// LogAnalyzer reads a .log file line-by-line,
public class LogAnalyzer {

    //Reads a log file and returns a list of parsed LogEntry objects.
    public static List<LogEntry> readLogFile(String filePath) {
        List<LogEntry> entries = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;

            // Read the file line-by-line
            while ((line = reader.readLine()) != null) {
                LogEntry entry = LogParser.parseLine(line);
                entries.add(entry);
            }

        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }

        return entries;
    }

    //High-level method that ties everything together:
    public static void analyzeFile(String filePath) {
        System.out.println("=== Analyzing File: " + filePath + " ===\n");

        List<LogEntry> entries = readLogFile(filePath);

        // Print parsed entries for visual check
        for (LogEntry entry : entries) {
            System.out.println(entry);
        }

        // Compute summary stats
        LogStats stats = new LogStats();
        stats.addAll(entries);
        stats.printSummary();

        System.out.println("\n=== File Analysis Complete ===");
    }
}
