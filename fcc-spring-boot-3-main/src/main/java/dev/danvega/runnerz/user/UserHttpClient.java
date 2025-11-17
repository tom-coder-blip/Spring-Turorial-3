package dev.danvega.runnerz.user;

import org.springframework.web.service.annotation.GetExchange;

import java.util.List;

// Declarative HTTP client interface for fetching User data
public interface UserHttpClient {

    // GET request to /users → returns a list of all users
    @GetExchange("/users")
    List<User> findAll();

    // GET request to /users/{id} → returns a single user by ID
    @GetExchange("/{id}")
    User findById(Integer id);

}