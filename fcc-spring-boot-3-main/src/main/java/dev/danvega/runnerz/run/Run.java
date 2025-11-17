package dev.danvega.runnerz.run;

// Validation annotations to enforce constraints
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Positive;

import java.time.Duration;
import java.time.LocalDateTime;

// Run is a record: a compact way to define an immutable data class
public record Run(
        Integer id, // Unique identifier for the run
        @NotEmpty // Title must not be empty
        String title,
        LocalDateTime startedOn, // Start time of the run
        LocalDateTime completedOn, // End time of the run
        @Positive // Miles must be a positive number
        Integer miles,
        Location location // Location object with geo details
) {

    // Compact constructor: validates that completedOn is after startedOn
    public Run {
        if (!completedOn.isAfter(startedOn)) {
            throw new IllegalArgumentException("Completed On must be after Started On");
        }
    }

    // Calculates total duration of the run
    public Duration getDuration() {
        return Duration.between(startedOn, completedOn);
    }

    // Calculates average pace (minutes per mile)
    public Integer getAvgPace() {
        return Math.toIntExact(getDuration().toMinutes() / miles);
    }
}