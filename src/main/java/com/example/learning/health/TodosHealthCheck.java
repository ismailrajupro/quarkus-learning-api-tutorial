package com.example.learning.health;

import com.example.learning.todo.Todo;
import jakarta.enterprise.context.ApplicationScoped;
import org.eclipse.microprofile.health.HealthCheck;
import org.eclipse.microprofile.health.HealthCheckResponse;
import org.eclipse.microprofile.health.Readiness;

/**
 * Spring Boot Actuator equivalent: custom readiness indicator.
 * Available at GET /q/health/readiness.
 */
@Readiness
@ApplicationScoped
public class TodosHealthCheck implements HealthCheck {

    @Override
    public HealthCheckResponse call() {
        long count = Todo.count();
        return HealthCheckResponse.named("todos-store")
                .status(count >= 0)
                .withData("todos", count)
                .build();
    }
}
