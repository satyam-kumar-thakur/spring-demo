package com.example.spring_demo.controller;

import com.example.spring_demo.constants.ApiPaths;
import com.example.spring_demo.dto.TodoDTO;
import com.example.spring_demo.entity.Todo;
import com.example.spring_demo.service.TodoService;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

// import java.util.List;


@RestController
@RequestMapping(ApiPaths.BASE + ApiPaths.TODOS)
public class TodoController {

    private final TodoService todoService;

    public TodoController(TodoService todoService) {
        this.todoService = todoService;
    }

    /**
     * Get all todos.
     * 
     * @GetMapping: Maps GET requests
     * Returns: 200 OK with list of todos
     */
    // @GetMapping
    // public ResponseEntity<List<TodoDTO>> getAll() {
    //     List<TodoDTO> todos = todoService.listAll();
    //     return ResponseEntity.ok(todos);
    // }

    @GetMapping
    public ResponseEntity<List<Todo>> getAll() {
        List<Todo> todos = todoService.listAll();
        return ResponseEntity.ok(todos);
    }

    /**
     * Get a todo by ID.
     * 
     * @PathVariable: Extracts value from URL path
     * URL: GET /api/todos/123
     * 
     * Returns: 200 OK with todo, or 404 if not found
     */
    @GetMapping("/{id}")
    public ResponseEntity<TodoDTO> getTodoById(@PathVariable Long id) {
        TodoDTO todo = todoService.getById(id);
        return ResponseEntity.ok(todo);
    }

    // =========================
    // CREATE
    // =========================
    @PostMapping
    public ResponseEntity<TodoDTO> createTodo(@RequestBody TodoDTO todoDTO) {
        TodoDTO created = todoService.create(todoDTO);
        return ResponseEntity.status(201).body(created);
    }

    // =========================
    // UPDATE
    // =========================
    @PutMapping("/{id}")
    public ResponseEntity<TodoDTO> updateTodo(
            @PathVariable Long id,
            @RequestBody TodoDTO todoDTO) {

        return ResponseEntity.ok(todoService.update(id, todoDTO));
    }

    // =========================
    // DELETE
    // =========================
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTodo(@PathVariable Long id) {
        todoService.delete(id);
        return ResponseEntity.noContent().build();
    }
    
}
