package dev.danvega.runnerz.user;

// Immutable data class (record) representing a User
public record User(
        Integer id,        // Unique identifier for the user
        String name,       // Full name of the user
        String username,   // Username (login or display handle)
        String email,      // Email address
        Address address,   // Nested Address object (street, city, geo, etc.)
        String phone,      // Phone number
        String website,    // Personal or company website
        Company company    // Nested Company object (name, catchphrase, etc.)
) {
}