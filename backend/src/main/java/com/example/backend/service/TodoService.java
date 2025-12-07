package com.example.backend.service;

import com.example.backend.dto.TodoRequest;
import com.example.backend.dto.TodoResponse;
import com.example.backend.model.Todo;
import com.example.backend.repository.TodoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

/**
 * Service providing business logic for Todo CRUD operations.
 */
// PUBLIC_INTERFACE
@Service
@Transactional
public class TodoService {

    private final TodoRepository repository;

    public TodoService(TodoRepository repository) {
        this.repository = repository;
    }

    // PUBLIC_INTERFACE
    /**
     * Creates a new Todo item from the provided request.
     * @param request TodoRequest containing a title and optional completed flag
     * @return TodoResponse representing created item
     */
    public TodoResponse create(TodoRequest request) {
        Todo todo = new Todo();
        todo.setTitle(request.getTitle());
        todo.setCompleted(Boolean.TRUE.equals(request.getCompleted()));
        Todo saved = repository.save(todo);
        return toResponse(saved);
    }

    // PUBLIC_INTERFACE
    /**
     * Returns all Todo items.
     * @return list of TodoResponse
     */
    @Transactional(readOnly = true)
    public List<TodoResponse> findAll() {
        return repository.findAll().stream().map(this::toResponse).collect(Collectors.toList());
    }

    // PUBLIC_INTERFACE
    /**
     * Finds a specific Todo by id.
     * @param id identifier
     * @return TodoResponse
     * @throws NoSuchElementException if not found
     */
    @Transactional(readOnly = true)
    public TodoResponse findById(Long id) {
        Todo todo = repository.findById(id).orElseThrow(() -> new NoSuchElementException("Todo not found"));
        return toResponse(todo);
    }

    // PUBLIC_INTERFACE
    /**
     * Updates a Todo by id with provided fields.
     * @param id identifier
     * @param request TodoRequest with updatable fields
     * @return updated TodoResponse
     */
    public TodoResponse update(Long id, TodoRequest request) {
        Todo todo = repository.findById(id).orElseThrow(() -> new NoSuchElementException("Todo not found"));
        if (request.getTitle() != null) {
            todo.setTitle(request.getTitle());
        }
        if (request.getCompleted() != null) {
            todo.setCompleted(request.getCompleted());
        }
        Todo saved = repository.save(todo);
        return toResponse(saved);
    }

    // PUBLIC_INTERFACE
    /**
     * Deletes a Todo by id.
     * @param id identifier
     */
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("Todo not found");
        }
        repository.deleteById(id);
    }

    private TodoResponse toResponse(Todo todo) {
        return new TodoResponse(
                todo.getId(),
                todo.getTitle(),
                todo.isCompleted(),
                todo.getCreatedAt(),
                todo.getUpdatedAt()
        );
    }
}
