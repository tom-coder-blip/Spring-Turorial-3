package dev.danvega.runnerz.user;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.List;

@Component // Marks this as a Spring-managed bean
class UserRestClient {

    private final RestClient restClient; // HTTP client for making API calls

    // Constructor builds a RestClient with a base URL
    public UserRestClient(RestClient.Builder builder) {
        this.restClient = builder
                .baseUrl("https://jsonplaceholder.typicode.com/") // External API base URL
                .build();
    }

    // GET /users → fetch all users as a List<User>
    List<User> findAll() {
        return restClient.get()
                .uri("/users")
                .retrieve()
                .body(new ParameterizedTypeReference<>() {}); // Handles generic List<User> type
    }

    // GET /users/{id} → fetch a single user by ID
    User findById(Integer id) {
        return restClient.get()
                .uri("/users/{id}", id)
                .retrieve()
                .body(User.class); // Maps response to a User object
    }
}