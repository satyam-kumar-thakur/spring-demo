package com.example.spring_demo.service;

import com.example.spring_demo.dto.TodoDTO;
import com.example.spring_demo.entity.Todo;
import com.example.spring_demo.mapper.TodoMapper;
import com.example.spring_demo.repository.TodoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TodoService {

    private final TodoRepository todoRepository;
    private final TodoMapper todoMapper;

    public TodoService(TodoRepository repository, TodoMapper todoMapper) {
        this.todoRepository = repository;
        this.todoMapper = todoMapper;
    }

    // public List<TodoDTO> listAll() {
    //     List<Todo> todos = todoRepository.findAll();
    //     return todoMapper.toDTOList(todos);
    // }
    public List<Todo> listAll() {
        return todoRepository.findAll();
    }

    /**
     * Get a product by ID.
     * Throws ResourceNotFoundException if product doesn't exist.
     */
    @Transactional(readOnly = true)
    public TodoDTO getById(Long id) {
        //handle not found case properly with exceptions of resouce not found
        Todo todo = todoRepository.findById(id).orElse(null);
        System.out.println("Todo found: " + todo);
        return todoMapper.toDTO(todo);
    }

    // =========================
    // CREATE
    // =========================
    @Transactional
    public TodoDTO create(TodoDTO todoDTO) {
        Todo todo = new Todo();

        todo.setName(todoDTO.getName());
        todo.setDescription(todoDTO.getDescription());
        todo.setPrice(todoDTO.getPrice());
        todo.setQuantity(todoDTO.getQuantity());
        todo.setCategory(todoDTO.getCategory());
        todo.setSku(todoDTO.getSku());
        todo.setActive(todoDTO.getActive());

        Todo saved = todoRepository.save(todo);

        return todoMapper.toDTO(saved);
    }

    // =========================
    // UPDATE
    // =========================
    @Transactional
    public TodoDTO update(Long id, TodoDTO todoDTO) {
        Todo existing = todoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Todo not found with id: " + id));

        existing.setName(todoDTO.getName());
        existing.setDescription(todoDTO.getDescription());
        existing.setPrice(todoDTO.getPrice());
        existing.setQuantity(todoDTO.getQuantity());
        existing.setCategory(todoDTO.getCategory());
        existing.setSku(todoDTO.getSku());
        existing.setActive(todoDTO.getActive());

        Todo updated = todoRepository.save(existing);

        return todoMapper.toDTO(updated);
    }

    // =========================
    // DELETE
    // =========================
    @Transactional
    public void delete(Long id) {
        Todo existing = todoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Todo not found with id: " + id));

        todoRepository.delete(existing);
    }
}
