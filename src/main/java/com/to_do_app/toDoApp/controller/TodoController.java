package com.to_do_app.toDoApp.controller;

import org.springframework.web.bind.annotation.*;

import com.to_do_app.toDoApp.entity.Task;
import com.to_do_app.toDoApp.entity.User;
import com.to_do_app.toDoApp.service.TodoService;

import java.util.List;

@RestController
@RequestMapping("/api")
public class TodoController {

    private final TodoService todoService;

    public TodoController(TodoService todoService) {
        this.todoService = todoService;
    }

    // User APIs
    @PostMapping("/users/register")
    public User register(@RequestBody User user) {
        return todoService.registerUser(user);
    }

    // Task APIs
    @PostMapping("/tasks")
    public Task addTask(@RequestBody Task task) {
        return todoService.addTask(task);
    }

    @GetMapping("/tasks/{username}")
    public List<Task> getTasks(@PathVariable String username) {
        User user = todoService.getUser(username);
        return todoService.getTasksByUser(user);
    }

    @DeleteMapping("/tasks/{id}")
    public String deleteTask(@PathVariable Long id) {
        todoService.deleteTask(id);
        return "Task deleted successfully!";
    }
}
