package dev.danvega.runnerz.run;

// Jackson for JSON parsing
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

// Logging
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

// Spring Boot annotations and interfaces
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.io.InputStream;

@Component // Marks this class as a Spring-managed bean
public class RunJsonDataLoader implements CommandLineRunner {

    // Logger for printing info to the console
    private static final Logger log = LoggerFactory.getLogger(RunJsonDataLoader.class);

    private final ObjectMapper objectMapper; // Used to parse JSON
    private final RunRepository runRepository; // Injected repository to save runs

    // Constructor injection with qualifier to specify JDBC implementation
    public RunJsonDataLoader(ObjectMapper objectMapper, @Qualifier("jdbcRunRepository") RunRepository runRepository) {
        this.objectMapper = objectMapper;
        this.runRepository = runRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        // Only load data if repository is empty
        if (runRepository.count() == 0) {
            try (InputStream inputStream = TypeReference.class.getResourceAsStream("/data/runs.json")) {
                // Parse JSON into Runs object
                Runs allRuns = objectMapper.readValue(inputStream, Runs.class);

                // Log and save all runs to repository
                log.info("Reading {} runs from JSON data and saving to in-memory collection.", allRuns.runs().size());
                runRepository.saveAll(allRuns.runs());
            } catch (IOException e) {
                // Handle file read errors
                throw new RuntimeException("Failed to read JSON data", e);
            }
        } else {
            // Skip loading if data already exists
            log.info("Not loading Runs from JSON data because the collection contains data.");
        }
    }
}