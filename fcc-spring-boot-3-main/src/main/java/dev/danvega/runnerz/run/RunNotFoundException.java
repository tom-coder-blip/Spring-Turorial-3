package dev.danvega.runnerz.run;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND) // When thrown, returns HTTP 404 to the client
public class RunNotFoundException extends RuntimeException {

    // Constructor sets a default error message
    public RunNotFoundException() {
        super("Run Not Found");
    }
}