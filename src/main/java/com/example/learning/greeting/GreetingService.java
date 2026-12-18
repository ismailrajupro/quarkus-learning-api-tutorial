package com.example.learning.greeting;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class GreetingService {

    private final GreetingConfig config;

    public GreetingService(GreetingConfig config) {
        this.config = config;
    }

    public String greet(String name) {
        String who = (name == null || name.isBlank()) ? "Quarkus" : name.trim();
        return config.message() + ", " + who + "!";
    }
}
