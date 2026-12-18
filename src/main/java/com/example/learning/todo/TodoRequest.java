package com.example.learning.todo;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.eclipse.microprofile.openapi.annotations.media.Schema;

@Schema(description = "Payload used to create or update a todo")
public class TodoRequest {

    @NotBlank
    @Size(max = 200)
    @Schema(description = "Todo title", required = true, maxLength = 200)
    public String title;

    @Schema(description = "Whether the todo is already completed")
    public Boolean completed;
}
