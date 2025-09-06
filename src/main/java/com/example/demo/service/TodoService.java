package com.example.demo.service;

import com.example.demo.model.Todo;
import com.example.demo.repository.TodoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class TodoService {

    private final TodoRepository todoRepository;

    public TodoService(TodoRepository todoRepository) {
        this.todoRepository = todoRepository;
    }

    public List<Todo> getAllTodos() {
        return todoRepository.findAll();
    }

    public Optional<Todo> getTodoById(Long id) {
        return todoRepository.findById(id);
    }

    public Todo createTodo(String title, String description) {
        Todo todo = new Todo(title, description);
        return todoRepository.save(todo);
    }

    public Optional<Todo> updateTodo(Long id, String title, String description, Boolean completed) {
        Optional<Todo> existingTodo = todoRepository.findById(id);
        if (existingTodo.isPresent()) {
            Todo todo = existingTodo.get();
            if (title != null) {
                todo.setTitle(title);
            }
            if (description != null) {
                todo.setDescription(description);
            }
            if (completed != null) {
                todo.setCompleted(completed);
            }
            todo.setUpdatedAt(LocalDateTime.now());
            return Optional.of(todoRepository.save(todo));
        }
        return Optional.empty();
    }

    public boolean deleteTodo(Long id) {
        if (todoRepository.existsById(id)) {
            todoRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public Optional<Todo> toggleTodoStatus(Long id) {
        Optional<Todo> todo = todoRepository.findById(id);
        if (todo.isPresent()) {
            Todo existingTodo = todo.get();
            existingTodo.setCompleted(!existingTodo.isCompleted());
            existingTodo.setUpdatedAt(LocalDateTime.now());
            return Optional.of(todoRepository.save(existingTodo));
        }
        return Optional.empty();
    }
}
