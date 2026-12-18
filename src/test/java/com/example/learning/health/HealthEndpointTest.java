package com.example.learning.health;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.containsString;

@QuarkusTest
class HealthEndpointTest {

    @Test
    void shouldExposeHealth() {
        given()
                .when().get("/q/health")
                .then()
                .statusCode(200)
                .body(containsString("UP"));
    }
}
