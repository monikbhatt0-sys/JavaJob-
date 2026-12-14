import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class App {
    public static void main(String[] args) {
        String timestamp = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

        System.out.println("========================================");
        System.out.println("Jenkins CI/CD Build Successful!");
        System.out.println("Timestamp: " + timestamp);
        System.out.println("Java Version: " + System.getProperty("java.version"));
        System.out.println("========================================");

        // Simple logic check to verify execution
        int result = add(10, 20);
        if (result == 30) {
            System.out.println("Test Passed: 10 + 20 = " + result);
        } else {
            System.err.println("Test Failed!");
            System.exit(1); // Non-zero exit code marks the Jenkins build as FAILED
        }
    }

    public static int add(int a, int b) {
        return a + b;
    }
}