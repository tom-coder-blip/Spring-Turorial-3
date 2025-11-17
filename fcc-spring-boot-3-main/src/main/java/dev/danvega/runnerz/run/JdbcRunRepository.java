package dev.danvega.runnerz.run;

import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;
import org.springframework.util.Assert;

import java.util.List;
import java.util.Optional;

@Repository // Marks this as a Spring-managed repository bean
public class JdbcRunRepository implements RunRepository {

    private final JdbcClient jdbcClient; // Simplified JDBC client for SQL queries

    // Constructor injection of JdbcClient
    public JdbcRunRepository(JdbcClient jdbcClient) {
        this.jdbcClient = jdbcClient;
    }

    // Retrieve all runs from the database
    public List<Run> findAll() {
        return jdbcClient.sql("select * from run")
                .query(Run.class)
                .list();
    }

    // Find a run by ID
    public Optional<Run> findById(Integer id) {
        return jdbcClient.sql("SELECT id,title,started_on,completed_on,miles,location FROM Run WHERE id = ?")
                .params(List.of(id))
                .query(Run.class)
                .optional();
    }

    // Insert a new run into the database
    public void create(Run run) {
        var updated = jdbcClient.sql("INSERT INTO Run(id,title,started_on,completed_on,miles,location) values(?,?,?,?,?,?)")
                .params(List.of(run.id(), run.title(), run.startedOn(), run.completedOn(), run.miles(), run.location().toString()))
                .update();

        // Ensure exactly one row was inserted
        Assert.state(updated == 1, "Failed to create run " + run.title());
    }

    // Update an existing run by ID
    public void update(Run run, Integer id) {
        var updated = jdbcClient.sql("update run set title = ?, started_on = ?, completed_on = ?, miles = ?, location = ? where id = ?")
                .params(List.of(run.title(), run.startedOn(), run.completedOn(), run.miles(), run.location().toString(), id))
                .update();

        // Ensure exactly one row was updated
        Assert.state(updated == 1, "Failed to update run " + run.title());
    }

    // Delete a run by ID
    public void delete(Integer id) {
        var updated = jdbcClient.sql("delete from run where id = ?")
                .params(List.of(id))
                .update();

        // Ensure exactly one row was deleted
        Assert.state(updated == 1, "Failed to delete run " + id);
    }

    // Count total runs in the database
    public int count() {
        return jdbcClient.sql("select * from run").query().listOfRows().size();
    }

    // Save multiple runs at once
    public void saveAll(List<Run> runs) {
        runs.forEach(this::create);
    }

    // Find runs by location (INDOOR/OUTDOOR)
    public List<Run> findByLocation(String location) {
        return jdbcClient.sql("select * from run where location = ?")
                .params(List.of(location))
                .query(Run.class)
                .list();
    }
}