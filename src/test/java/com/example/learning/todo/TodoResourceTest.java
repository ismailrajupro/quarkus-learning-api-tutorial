package com.example.learning.todo;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.*;
import static org.hamcrest.Matchers.hasSize;

@QuarkusTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class TodoResourceTest {

    @Test
    @Order(1)
    void shouldCreateTodo() {
        given()
                .contentType("application/json")
                .body("""
                        {"title":"Learn Quarkus","completed":false}
                        """)
                .when().post("/api/todos")
                .then()
                .statusCode(201)
                .body("id", notNullValue())
                .body("title", is("Learn Quarkus"))
                .body("completed", is(false));
    }

    @Test
    @Order(2)
    void shouldListTodos() {
        given()
                .when().get("/api/todos")
                .then()
                .statusCode(200)
                .body("$", hasSize(1))
                .body("[0].title", is("Learn Quarkus"));
    }

    @Test
    @Order(3)
    void shouldUpdateTodo() {
        given()
                .contentType("application/json")
                .body("""
                        {"title":"Learn Quarkus deeply","completed":true}
                        """)
                .when().put("/api/todos/1")
                .then()
                .statusCode(200)
                .body("title", is("Learn Quarkus deeply"))
                .body("completed", is(true));
    }

    @Test
    @Order(4)
    void shouldRejectInvalidCreate() {
        given()
                .contentType("application/json")
                .body("""
                        {"title":""}
                        """)
                .when().post("/api/todos")
                .then()
                .statusCode(400)
                .body("status", is(400));
    }

    @Test
    @Order(5)
    void shouldReturnNotFoundForMissingTodo() {
        given()
                .when().get("/api/todos/999")
                .then()
                .statusCode(404)
                .body("status", is(404));
    }

    @Test
    @Order(6)
    void shouldDeleteTodo() {
        given()
                .when().delete("/api/todos/1")
                .then()
                .statusCode(204);
    }
}
