package dev.danvega.runnerz.run;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@RestController // Marks this class as a REST controller
@RequestMapping("/api/runs") // Base URL for all endpoints in this controller
class RunController {

    private final JdbcRunRepository runRepository; // Repository dependency

    // Constructor injection of JdbcRunRepository
    RunController(JdbcRunRepository runRepository) {
        this.runRepository = runRepository;
    }

    // GET /api/runs → return all runs
    @GetMapping
    List<Run> findAll() {
        return runRepository.findAll();
    }

    // GET /api/runs/{id} → return run by ID, or 404 if not found
    @GetMapping("/{id}")
    Run findById(@PathVariable Integer id) {
        Optional<Run> run = runRepository.findById(id);
        if(run.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Run not found.");
        }
        return run.get();
    }

    // POST /api/runs → create a new run
    @ResponseStatus(HttpStatus.CREATED) // Return 201 Created on success
    @PostMapping
    void create(@Valid @RequestBody Run run) {
        runRepository.create(run);
    }

    // PUT /api/runs/{id} → update an existing run
    @ResponseStatus(HttpStatus.NO_CONTENT) // Return 204 No Content on success
    @PutMapping("/{id}")
    void update(@Valid @RequestBody Run run, @PathVariable Integer id) {
        runRepository.update(run, id);
    }

    // DELETE /api/runs/{id} → delete a run by ID
    @ResponseStatus(HttpStatus.NO_CONTENT) // Return 204 No Content on success
    @DeleteMapping("/{id}")
    void delete(@PathVariable Integer id) {
        runRepository.delete(id);
    }

    // GET /api/runs?location=INDOOR → filter runs by location
    @GetMapping("/search")
    List<Run> findByLocation(@RequestParam String location) {
        return runRepository.findByLocation(location);
    }
}
