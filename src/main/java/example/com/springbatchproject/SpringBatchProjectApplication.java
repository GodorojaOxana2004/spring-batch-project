package example.com.springbatchproject;

import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.core.io.ClassPathResource;

import java.io.BufferedReader;
import java.io.InputStreamReader;

@SpringBootApplication
@EnableBatchProcessing
public class SpringBatchProjectApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringBatchProjectApplication.class, args);
    }

    @Bean
    public CommandLineRunner diagnosticRunner() {
        return args -> {
            System.out.println("\n" + "=".repeat(80));
            System.out.println("CSV FILE DIAGNOSTIC CHECK");
            System.out.println("=".repeat(80));

            ClassPathResource resource = new ClassPathResource(
                    "annual-enterprise-survey-2024-financial-year-provisional.csv"
            );

            System.out.println("File exists: " + resource.exists());

            if (resource.exists()) {
                System.out.println("File path: " + resource.getPath());
                System.out.println("File URL: " + resource.getURL());

                try (BufferedReader reader = new BufferedReader(
                        new InputStreamReader(resource.getInputStream(), "UTF-8"))) {

                    System.out.println("\n--- FIRST 5 LINES OF CSV ---");
                    for (int i = 0; i < 5; i++) {
                        String line = reader.readLine();
                        if (line == null) {
                            System.out.println("Line " + i + ": [END OF FILE]");
                            break;
                        }
                        System.out.println("Line " + i + " (" + line.length() + " chars): " +
                                (line.length() > 200 ? line.substring(0, 200) + "..." : line));
                    }

                    // Подсчёт общего количества строк
                    int totalLines = 5;
                    while (reader.readLine() != null) {
                        totalLines++;
                    }
                    System.out.println("\n📊 Total lines in file: " + totalLines);

                } catch (Exception e) {
                    System.err.println("❌ Error reading file: " + e.getMessage());
                    e.printStackTrace();
                }
            } else {
                System.err.println("❌ FILE NOT FOUND!");
                System.err.println("Expected location: src/main/resources/");
                System.err.println("Expected filename: annual-enterprise-survey-2024-financial-year-provisional.csv");
            }

            System.out.println("=".repeat(80) + "\n");
        };
    }
}