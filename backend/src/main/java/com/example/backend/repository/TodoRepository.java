package com.example.backend.repository;

import com.example.backend.model.Todo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository interface for Todo entities.
 * Extends JpaRepository to provide CRUD operations out of the box.
 */
// PUBLIC_INTERFACE
@Repository
public interface TodoRepository extends JpaRepository<Todo, Long> {
    /** This interface inherits standard CRUD methods from JpaRepository. */
}
