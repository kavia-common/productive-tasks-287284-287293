package com.example.backend.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * DTO representing the payload to create or update a Todo item.
 */
// PUBLIC_INTERFACE
public class TodoRequest {

    @Schema(description = "Title for the Todo item", example = "Buy groceries", maxLength = 200)
    @NotBlank(message = "Title must not be blank")
    @Size(max = 200, message = "Title must be at most 200 characters")
    private String title;

    @Schema(description = "Whether the Todo is completed", example = "false")
    private Boolean completed = Boolean.FALSE;

    public TodoRequest() {
    }

    public TodoRequest(String title, Boolean completed) {
        this.title = title;
        this.completed = completed;
    }

    // PUBLIC_INTERFACE
    /** Returns the title for the Todo item. */
    public String getTitle() {
        return title;
    }

    // PUBLIC_INTERFACE
    /** Sets the title for the Todo item. */
    public void setTitle(String title) {
        this.title = title;
    }

    // PUBLIC_INTERFACE
    /** Returns whether the Todo is completed (nullable, defaults to false). */
    public Boolean getCompleted() {
        return completed;
    }

    // PUBLIC_INTERFACE
    /** Sets whether the Todo is completed. */
    public void setCompleted(Boolean completed) {
        this.completed = completed;
    }
}
