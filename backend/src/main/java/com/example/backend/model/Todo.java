package com.example.backend.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

/**
 * JPA Entity representing a Todo item.
 * Uses H2-compatible defaults and Hibernate auto DDL for schema generation.
 */
@Entity
@Table(name = "todos")
public class Todo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Title must not be blank")
    @Size(max = 200, message = "Title must be at most 200 characters")
    @Column(nullable = false, length = 200)
    private String title;

    @Column(nullable = false)
    private boolean completed = false;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(nullable = false)
    private LocalDateTime updatedAt;

    public Todo() {
        // default constructor
    }

    public Todo(String title) {
        this.title = title;
        this.completed = false;
    }

    public Todo(String title, boolean completed) {
        this.title = title;
        this.completed = completed;
    }

    @PrePersist
    protected void onCreate() {
        LocalDateTime now = LocalDateTime.now();
        this.createdAt = now;
        this.updatedAt = now;
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

    // PUBLIC_INTERFACE
    /** Returns the id of the Todo entity. */
    public Long getId() {
        return id;
    }

    // PUBLIC_INTERFACE
    /** Sets the id of the Todo entity. Typically managed by JPA. */
    public void setId(Long id) {
        this.id = id;
    }

    // PUBLIC_INTERFACE
    /** Returns the title for the Todo item. */
    public String getTitle() {
        return title;
    }

    // PUBLIC_INTERFACE
    /** Sets the title for the Todo item (max length 200, not blank). */
    public void setTitle(String title) {
        this.title = title;
    }

    // PUBLIC_INTERFACE
    /** Returns whether the Todo item is completed. */
    public boolean isCompleted() {
        return completed;
    }

    // PUBLIC_INTERFACE
    /** Sets whether the Todo item is completed. */
    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    // PUBLIC_INTERFACE
    /** Returns the creation timestamp for the Todo item. */
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    // PUBLIC_INTERFACE
    /** Sets the creation timestamp (usually managed by lifecycle callbacks). */
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    // PUBLIC_INTERFACE
    /** Returns the last update timestamp for the Todo item. */
    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    // PUBLIC_INTERFACE
    /** Sets the last update timestamp (usually managed by lifecycle callbacks). */
    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
