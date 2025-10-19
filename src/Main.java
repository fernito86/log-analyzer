import com.kevin.logs.LogAnalyzer;

public class Main {
    public static void main(String[] args) {
        // Path to your sample log file
        String filePath = "resources/sample.log";

        // Analyze the log file using the new class
        LogAnalyzer.analyzeFile(filePath);
    }
}
