package com.example.backend.controller;

import com.example.backend.dto.TodoRequest;
import com.example.backend.dto.TodoResponse;
import com.example.backend.service.TodoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.NoSuchElementException;

/**
 * REST controller exposing CRUD endpoints for Todo items.
 * Provides OpenAPI annotations for documentation.
 */
// PUBLIC_INTERFACE
@RestController
@RequestMapping(path = "/api/todos", produces = MediaType.APPLICATION_JSON_VALUE)
@Tag(name = "Todos", description = "CRUD operations for Todo items")
public class TodoController {

    private final TodoService service;

    public TodoController(TodoService service) {
        this.service = service;
    }

    // PUBLIC_INTERFACE
    @Operation(
            summary = "List all todos",
            description = "Returns a list of all Todo items",
            responses = {
                    @ApiResponse(responseCode = "200", description = "List of todos",
                            content = @Content(mediaType = "application/json",
                                    schema = @Schema(implementation = TodoResponse.class)))
            }
    )
    @GetMapping
    public ResponseEntity<List<TodoResponse>> getAll() {
        return ResponseEntity.ok(service.findAll());
    }

    // PUBLIC_INTERFACE
    @Operation(
            summary = "Get a todo by id",
            description = "Returns a single Todo item by its id",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Todo found",
                            content = @Content(schema = @Schema(implementation = TodoResponse.class))),
                    @ApiResponse(responseCode = "404", description = "Todo not found")
            }
    )
    @GetMapping("/{id}")
    public ResponseEntity<?> getById(
            @Parameter(description = "ID of the Todo") @PathVariable Long id
    ) {
        try {
            return ResponseEntity.ok(service.findById(id));
        } catch (NoSuchElementException notFound) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ErrorResponse.create(notFound, HttpStatus.NOT_FOUND, notFound.getMessage()));
        }
    }

    // PUBLIC_INTERFACE
    @Operation(
            summary = "Create a new todo",
            description = "Creates a new Todo item",
            responses = {
                    @ApiResponse(responseCode = "201", description = "Todo created",
                            content = @Content(schema = @Schema(implementation = TodoResponse.class))),
                    @ApiResponse(responseCode = "400", description = "Invalid input")
            }
    )
    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> create(@Valid @RequestBody TodoRequest request) {
        TodoResponse created = service.create(request);
        return ResponseEntity
                .created(URI.create("/api/todos/" + created.getId()))
                .body(created);
    }

    // PUBLIC_INTERFACE
    @Operation(
            summary = "Update a todo",
            description = "Updates an existing Todo item by id",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Todo updated",
                            content = @Content(schema = @Schema(implementation = TodoResponse.class))),
                    @ApiResponse(responseCode = "404", description = "Todo not found"),
                    @ApiResponse(responseCode = "400", description = "Invalid input")
            }
    )
    @PutMapping(path = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> update(
            @Parameter(description = "ID of the Todo") @PathVariable Long id,
            @Valid @RequestBody TodoRequest request
    ) {
        try {
            return ResponseEntity.ok(service.update(id, request));
        } catch (NoSuchElementException notFound) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ErrorResponse.create(notFound, HttpStatus.NOT_FOUND, notFound.getMessage()));
        }
    }

    // PUBLIC_INTERFACE
    @Operation(
            summary = "Delete a todo",
            description = "Deletes a Todo item by id",
            responses = {
                    @ApiResponse(responseCode = "204", description = "Todo deleted"),
                    @ApiResponse(responseCode = "404", description = "Todo not found")
            }
    )
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@Parameter(description = "ID of the Todo") @PathVariable Long id) {
        try {
            service.delete(id);
            return ResponseEntity.noContent().build();
        } catch (NoSuchElementException notFound) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ErrorResponse.create(notFound, HttpStatus.NOT_FOUND, notFound.getMessage()));
        }
    }
}
