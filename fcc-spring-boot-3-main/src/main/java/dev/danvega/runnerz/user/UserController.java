package dev.danvega.runnerz.user;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController // Marks this class as a REST controller (handles HTTP requests)
@RequestMapping("/users") // Base URL path for all endpoints in this controller
class UserController {

    private final UserHttpClient client; // Dependency for making HTTP calls to external API

    // Constructor injection: Spring provides the UserHttpClient bean
    UserController(UserHttpClient client) {
        this.client = client;
    }

    @GetMapping("") // Handles GET requests to /users
    List<User> findAll() {
        // Delegates to UserHttpClient to fetch all users
        return client.findAll();
    }

    @GetMapping("/{id}") // Handles GET requests to /users/{id}
    User findById(@PathVariable Integer id) {
        // Delegates to UserHttpClient to fetch a single user by ID
        return client.findById(id);
    }

}