package com.example.learning.todo;

import org.eclipse.microprofile.openapi.annotations.media.Schema;

import java.time.Instant;

@Schema(description = "Todo response")
public record TodoResponse(
        @Schema(description = "Generated todo id") Long id,
        @Schema(description = "Todo title") String title,
        @Schema(description = "Whether the todo is completed") boolean completed,
        @Schema(description = "Creation timestamp") Instant createdAt
) {

    static TodoResponse from(Todo todo) {
        return new TodoResponse(todo.id, todo.title, todo.completed, todo.createdAt);
    }
}
