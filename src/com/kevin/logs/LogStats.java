package com.kevin.logs;

import java.util.EnumMap;
import java.util.List;


// log stats counts how many log entries of each LoLevel appear (INFO, WARN, ERROR, UNKNOWN)

public class LogStats {

    //we use an EnumMap to map each LogLevel to its count
    private final EnumMap<LogLevel, Integer> counts= new EnumMap<>(LogLevel.class);

    //Constructor initializes counts to zero for each LogLevel
    public LogStats() {
        for (LogLevel level : LogLevel.values()) {
            counts.put(level, 0);
        }
    }

    //add one LogEntry to the statistics

    public void add(LogEntry entry) {
        LogLevel level = entry.getLevel();
        counts.put(level, counts.get(level) + 1);
    }

    // add a whole list of entries at once

    public void addAll(List<LogEntry> entries) {
        for (LogEntry entry : entries) {
            add(entry);
        }
    }

    //print a readable summary of the counts
    public void printSummary(){
        System.out.println("Log Level Summary:");
        for (LogLevel level : LogLevel.values()) {
            System.out.println(level + ": " + counts.get(level));
        }
    }

    //Optional: returns the count for a specific level.
    //example: stats.getCount(Log.Level.ERROR)

    public int getCount(LogLevel level){
        return counts.get(level);
    }
   

}
