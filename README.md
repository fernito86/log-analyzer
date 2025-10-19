# Log Analyzer (Java)

A simple, modular **Java Log Analyzer** that reads '.log.' files, parses log entries using regular expressions, and provides a summary of log levels such as INFO, WARN, and ERROR

--

How it works 
1.**LogParser** - Uses regex to parse each line of the log file into 
-Timestamp('Instant')
-Log Level('INFO, WARN, ERROR, or UNKNOWN)
-Message text

2.**LogEntry** - Represents one parsed line of log data


3. **LogStats** - Counts occurrences of each log level using "EnumMap"


4. **LogAnalyzer** - Reads a '.log' file, parses lines into 'LogEntry' objects, and prints both entries and a summary report.


##  Example Input (`resources/sample.log`)
2024-06-01T12:00:00Z [INFO] Boot complete.
2024-06-01T12:05:00Z [WARN] Disk space low.
2024-06-01T12:10:00Z [ERROR] Service crashed: code=502.
Invalid line without format
2024-06-01T12:15:00Z [INFO] Recovered successfully.

##  Example Output
=== Analyzing File: resources/sample.log ===

2024-06-01T12:00:00Z [INFO] Boot complete.
2024-06-01T12:05:00Z [WARN] Disk space low.
2024-06-01T12:10:00Z [ERROR] Service crashed: code=502.
2025-10-19T22:55:20.728187200Z [UNKNOWN] Invalid line without format
2024-06-01T12:15:00Z [INFO] Recovered successfully.

==== Log Summary ====
INFO : 2
WARN : 1
ERROR : 1
UNKNOWN: 1

=== File Analysis Complete ===


Features

Regex-based parsing for flexible log formats

Handles malformed lines safely

Counts and summarizes log levels

Clean, modular code (easily extendable)

Kevin Fernandez
U.S. Navy Veteran · IT Major · Java Developer in training
GitHub:

