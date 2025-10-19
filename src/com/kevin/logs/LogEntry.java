package com.kevin.logs;

import java.time.Instant;

// LogEntry represents a single log entry with a timestamp, log level, and message.

public class LogEntry {
    private final Instant timestamp; // when the event happened (date/time)
    private final LogLevel level; // Severity level(Info, Warn, Error, Unknown)
    private final String message; // Text of the log message itself 

    //^ fields
    //final- once set in the constructor cannot be changed

    //Constructor: runs automatically when new LogEntry is created
    //assigns values to the fields above
    public LogEntry(Instant timestamp, LogLevel level, String message) {
        this.timestamp = timestamp;
        this.level = level;
        this.message = message;
    }

    //Getters: allow other classes to read the private data
    //follows the naming convention "get<FieldName>"
    public Instant getTimestamp() {
        return timestamp;
    }
    public LogLevel getLevel(){
        return level;
    }
    public String getMessage(){
        return message;
    }
    // to String()
    // displays the log entry in a readable format
    @Override
    public String toString() {
        return timestamp + " [" + level + "] " + message;
    }

}
