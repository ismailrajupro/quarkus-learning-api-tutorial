package com.example.learning.todo;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

import java.util.List;

/**
 * Spring Boot equivalent: @Service + Spring Data JPA repository calls.
 *
 * In Quarkus, @Transactional starts/commits/rolls back the database transaction.
 * Panache's static methods on the entity are the repository layer.
 */
@ApplicationScoped
public class TodoService {

    public List<TodoResponse> listAll() {
        return Todo.listAll().stream()
                .map(todo -> (Todo) todo)
                .map(TodoResponse::from)
                .toList();
    }

    public TodoResponse findById(Long id) {
        return Todo.<Todo> findByIdOptional(id)
                .map(TodoResponse::from)
                .orElseThrow(() -> new TodoNotFoundException(id));
    }

    @Transactional
    public TodoResponse create(TodoRequest request) {
        Todo todo = new Todo(request.title.trim());
        if (request.completed != null) {
            todo.completed = request.completed;
        }
        todo.persist();
        return TodoResponse.from(todo);
    }

    @Transactional
    public TodoResponse update(Long id, TodoRequest request) {
        Todo todo = Todo.<Todo> findByIdOptional(id)
                .orElseThrow(() -> new TodoNotFoundException(id));

        todo.title = request.title.trim();
        if (request.completed != null) {
            todo.completed = request.completed;
        }
        return TodoResponse.from(todo);
    }

    @Transactional
    public void delete(Long id) {
        if (!Todo.deleteById(id)) {
            throw new TodoNotFoundException(id);
        }
    }
}
