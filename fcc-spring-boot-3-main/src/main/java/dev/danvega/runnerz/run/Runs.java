package dev.danvega.runnerz.run;

import java.util.List;

// Wrapper record that holds a list of Run objects
public record Runs(List<Run> runs) {
    // No extra logic here — just a simple container
    // Useful when reading JSON arrays of runs into one object
}
