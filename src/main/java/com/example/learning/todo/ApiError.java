package com.example.learning.todo;

import org.eclipse.microprofile.openapi.annotations.media.Schema;

import java.time.Instant;

@Schema(description = "Standard error response for validation and not-found errors")
public record ApiError(int status, String message, Instant timestamp) {
}
