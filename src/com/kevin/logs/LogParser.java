package com.kevin.logs;

import java.time.Instant;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class LogParser {

    // Matches timestamps [INFO] Message text
    private static final Pattern LOG_PATTERN = Pattern.compile(
        "^(\\d{4}-\\d{2}-\\d{2}T\\d{2}:\\d{2}:\\d{2}Z) \\[([A-Za-z]+)\\] (.+)$"
    );

    public static LogEntry parseLine(String line) {
        line = line.trim(); // remove hidden spaces or tabs

        Matcher matcher = LOG_PATTERN.matcher(line);
        System.out.println("Testing line: " + line + " → matches? " + matcher.matches());

        //  If the regex matches, extract values and build a proper LogEntry
        if (matcher.matches()) {
            try {
                String timestampStr = matcher.group(1).trim();
                String levelStr = matcher.group(2).trim().replaceAll("[^A-Za-z]", "").toUpperCase();
                String message = matcher.group(3).trim();

                Instant timestamp = Instant.parse(timestampStr);

                LogLevel level;
                try {
                    level = LogLevel.valueOf(levelStr);
                } catch (IllegalArgumentException e) {
                    level = LogLevel.UNKNOWN;
                }

                // Return a valid parsed entry
                return new LogEntry(timestamp, level, message);

            } catch (Exception e) {
                System.err.println("Error parsing line: " + e.getMessage());
            }
        }

        // Only used if the line didn’t match the pattern
        return new LogEntry(Instant.now(), LogLevel.UNKNOWN, line);
    }
}



