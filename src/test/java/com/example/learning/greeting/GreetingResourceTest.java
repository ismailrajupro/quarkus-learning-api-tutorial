package com.example.learning.greeting;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.is;

@QuarkusTest
class GreetingResourceTest {

    @Test
    void shouldGreetDefaultName() {
        given()
                .when().get("/hello")
                .then()
                .statusCode(200)
                .body(is("Hello from Quarkus, Quarkus!"));
    }

    @Test
    void shouldGreetProvidedName() {
        given()
                .queryParam("name", "Spring Developer")
                .when().get("/hello")
                .then()
                .statusCode(200)
                .body(is("Hello from Quarkus, Spring Developer!"));
    }
}
