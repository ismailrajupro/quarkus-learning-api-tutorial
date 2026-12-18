package com.example.learning.openapi;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.containsString;

@QuarkusTest
class OpenApiTest {

    @Test
    void shouldExposeOpenApiSpec() {
        given()
                .when().get("/q/openapi")
                .then()
                .statusCode(200)
                .body(containsString("openapi:"))
                .body(containsString("/api/todos"))
                .body(containsString("/hello"));
    }

    @Test
    void shouldExposeOpenApiSpecAsJson() {
        given()
                .queryParam("format", "json")
                .when().get("/q/openapi")
                .then()
                .statusCode(200)
                .body(containsString("\"openapi\""))
                .body(containsString("\"/api/todos\""))
                .body(containsString("\"/hello\""));
    }
}
