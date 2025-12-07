package com.example.backend.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

/**
 * DTO representing data returned for a Todo item.
 */
// PUBLIC_INTERFACE
public class TodoResponse {

    @Schema(description = "Unique identifier of the Todo item", example = "1")
    private Long id;

    @Schema(description = "Title for the Todo item", example = "Buy groceries")
    private String title;

    @Schema(description = "Whether the Todo is completed", example = "false")
    private boolean completed;

    @Schema(description = "Creation timestamp (ISO 8601)", example = "2025-01-01T12:00:00")
    private LocalDateTime createdAt;

    @Schema(description = "Last update timestamp (ISO 8601)", example = "2025-01-01T12:30:00")
    private LocalDateTime updatedAt;

    public TodoResponse() {}

    public TodoResponse(Long id, String title, boolean completed, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.title = title;
        this.completed = completed;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    // PUBLIC_INTERFACE
    /** Returns the id of the Todo. */
    public Long getId() {
        return id;
    }

    // PUBLIC_INTERFACE
    /** Sets the id of the Todo. */
    public void setId(Long id) {
        this.id = id;
    }

    // PUBLIC_INTERFACE
    /** Returns the title of the Todo. */
    public String getTitle() {
        return title;
    }

    // PUBLIC_INTERFACE
    /** Sets the title of the Todo. */
    public void setTitle(String title) {
        this.title = title;
    }

    // PUBLIC_INTERFACE
    /** Returns whether the Todo is completed. */
    public boolean isCompleted() {
        return completed;
    }

    // PUBLIC_INTERFACE
    /** Sets whether the Todo is completed. */
    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    // PUBLIC_INTERFACE
    /** Returns creation timestamp. */
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    // PUBLIC_INTERFACE
    /** Sets creation timestamp. */
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    // PUBLIC_INTERFACE
    /** Returns update timestamp. */
    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    // PUBLIC_INTERFACE
    /** Sets update timestamp. */
    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
