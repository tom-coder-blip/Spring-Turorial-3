package dev.danvega.runnerz.user;

// Immutable data class (record) representing a user's address
public record Address(
        String street,   // Street name (e.g., "Main St")
        String suite,    // Apartment or suite number
        String city,     // City name
        String zipcode,  // Postal/ZIP code
        Geo geo          // Nested Geo object (latitude & longitude)
) {
}
