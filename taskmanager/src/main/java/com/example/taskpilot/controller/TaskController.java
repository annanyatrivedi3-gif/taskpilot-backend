package com.example.taskpilot.controller;

import com.example.taskpilot.model.Task;
import com.example.taskpilot.model.TaskStatus;
import com.example.taskpilot.service.TaskService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    private final TaskService service;

    public TaskController(TaskService service) {
        this.service = service;
    }

    // Create a task
    @PostMapping
    public Task createTask(@RequestBody Task task) {
        return service.createTask(task);
    }

    // Get tasks by user
    @GetMapping("/user/{name}")
    public List<Task> getTasks(@PathVariable String name) {
        return service.getTasksByUser(name);
    }

    // Update task status
    @PutMapping("/{id}/status")
    public Task updateStatus(@PathVariable Long id,
                             @RequestParam TaskStatus status) {
        return service.updateTaskStatus(id, status);
    }

    // Delete a task
    @DeleteMapping("/{id}")
    public void deleteTask(@PathVariable Long id) {
        service.deleteTask(id);
    }
}
