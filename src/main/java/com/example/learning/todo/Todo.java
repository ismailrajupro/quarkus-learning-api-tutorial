package com.example.learning.todo;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import java.time.Instant;

/**
 * Panache active record entity.
 *
 * Spring Boot equivalent: an @Entity class + a JpaRepository interface.
 * Here, PanacheEntity supplies the id and repository-style static methods
 * such as findById, listAll, persist, and delete.
 */
@Entity
@Table(name = "todos")
public class Todo extends PanacheEntity {

    @Column(nullable = false)
    public String title;

    public boolean completed;

    @Column(nullable = false, updatable = false)
    public Instant createdAt;

    public Todo() {
        // required by JPA
    }

    public Todo(String title) {
        this.title = title;
        this.completed = false;
        this.createdAt = Instant.now();
    }
}
