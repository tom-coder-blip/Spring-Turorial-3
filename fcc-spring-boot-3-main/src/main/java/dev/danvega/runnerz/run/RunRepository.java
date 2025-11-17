package dev.danvega.runnerz.run;

import java.util.List;
import java.util.Optional;

// Repository interface defining data access operations for Run objects
public interface RunRepository {

    // Retrieve all runs
    List<Run> findAll();

    // Find a run by its ID (may or may not exist, so wrapped in Optional)
    Optional<Run> findById(Integer id);

    // Create a new run entry
    void create(Run run);

    // Update an existing run by ID
    void update(Run run, Integer id);

    // Delete a run by ID
    void delete(Integer id);

    // Count total runs stored
    int count();

    // Save multiple runs at once (bulk insert)
    void saveAll(List<Run> runs);

    // Find runs by location (e.g., INDOOR or OUTDOOR)
    List<Run> findByLocation(String location);
}