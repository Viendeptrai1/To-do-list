package com.example.demo.controller;

import com.example.demo.model.Todo;
import com.example.demo.service.TodoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/todos")
public class TodoController {

    private final TodoService todoService;

    public TodoController(TodoService todoService) {
        this.todoService = todoService;
    }

    // Web view endpoints

    @GetMapping
    public String listTodos(Model model) {
        List<Todo> todos = todoService.getAllTodos();
        model.addAttribute("todos", todos);
        return "todos/index";
    }

    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("todo", new Todo());
        return "todos/create";
    }

    @PostMapping
    public String createTodo(@ModelAttribute Todo todo, RedirectAttributes redirectAttributes) {
        todoService.createTodo(todo.getTitle(), todo.getDescription());
        redirectAttributes.addFlashAttribute("message", "Todo created successfully!");
        return "redirect:/todos";
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        Optional<Todo> todo = todoService.getTodoById(id);
        if (todo.isPresent()) {
            model.addAttribute("todo", todo.get());
            return "todos/edit";
        } else {
            redirectAttributes.addFlashAttribute("error", "Todo not found!");
            return "redirect:/todos";
        }
    }

    @PostMapping("/{id}")
    public String updateTodo(@PathVariable Long id, @ModelAttribute Todo todo, RedirectAttributes redirectAttributes) {
        Optional<Todo> updatedTodo = todoService.updateTodo(id, todo.getTitle(), todo.getDescription(), todo.isCompleted());
        if (updatedTodo.isPresent()) {
            redirectAttributes.addFlashAttribute("message", "Todo updated successfully!");
        } else {
            redirectAttributes.addFlashAttribute("error", "Todo not found!");
        }
        return "redirect:/todos";
    }

    @PostMapping("/{id}/toggle")
    public String toggleTodoStatus(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        Optional<Todo> todo = todoService.toggleTodoStatus(id);
        if (todo.isPresent()) {
            redirectAttributes.addFlashAttribute("message", "Todo status updated!");
        } else {
            redirectAttributes.addFlashAttribute("error", "Todo not found!");
        }
        return "redirect:/todos";
    }

    @PostMapping("/{id}/delete")
    public String deleteTodo(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        boolean deleted = todoService.deleteTodo(id);
        if (deleted) {
            redirectAttributes.addFlashAttribute("message", "Todo deleted successfully!");
        } else {
            redirectAttributes.addFlashAttribute("error", "Todo not found!");
        }
        return "redirect:/todos";
    }

    // REST API endpoints

    @GetMapping("/api")
    @ResponseBody
    public ResponseEntity<List<Todo>> getAllTodosApi() {
        List<Todo> todos = todoService.getAllTodos();
        return ResponseEntity.ok(todos);
    }

    @GetMapping("/api/{id}")
    @ResponseBody
    public ResponseEntity<Todo> getTodoByIdApi(@PathVariable Long id) {
        Optional<Todo> todo = todoService.getTodoById(id);
        return todo.map(ResponseEntity::ok)
                   .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/api")
    @ResponseBody
    public ResponseEntity<Todo> createTodoApi(@RequestBody Todo todo) {
        Todo createdTodo = todoService.createTodo(todo.getTitle(), todo.getDescription());
        return ResponseEntity.ok(createdTodo);
    }

    @PutMapping("/api/{id}")
    @ResponseBody
    public ResponseEntity<Todo> updateTodoApi(@PathVariable Long id, @RequestBody Todo todo) {
        Optional<Todo> updatedTodo = todoService.updateTodo(id, todo.getTitle(), todo.getDescription(), todo.isCompleted());
        return updatedTodo.map(ResponseEntity::ok)
                         .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/api/{id}")
    @ResponseBody
    public ResponseEntity<Void> deleteTodoApi(@PathVariable Long id) {
        boolean deleted = todoService.deleteTodo(id);
        return deleted ? ResponseEntity.ok().build() : ResponseEntity.notFound().build();
    }
}
