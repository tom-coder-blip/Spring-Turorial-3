package dev.danvega.runnerz;

// Importing the UserHttpClient interface for making HTTP calls
import dev.danvega.runnerz.user.UserHttpClient;

// Spring Boot core imports
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

// HTTP client and proxy factory for REST calls
import org.springframework.web.client.RestClient;
import org.springframework.web.client.support.RestClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;

@SpringBootApplication // Marks this as the main Spring Boot application
public class Application {

    public static void main(String[] args) {
        // Starts the Spring Boot application
        SpringApplication.run(Application.class, args);
    }

    @Bean // Registers a bean to inject UserHttpClient wherever needed
    UserHttpClient userHttpClient() {
        // Creates a RestClient targeting the JSONPlaceholder API
        RestClient restClient = RestClient.create("https://jsonplaceholder.typicode.com/");

        // Builds a proxy factory to generate HTTP client implementations
        HttpServiceProxyFactory factory = HttpServiceProxyFactory
                .builderFor(RestClientAdapter.create(restClient))
                .build();

        // Returns a dynamic implementation of UserHttpClient
        return factory.createClient(UserHttpClient.class);
    }
}