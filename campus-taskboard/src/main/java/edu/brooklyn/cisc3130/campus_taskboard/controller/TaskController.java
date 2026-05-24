package edu.brooklyn.cisc3130.campus_taskboard.controller;

import edu.brooklyn.cisc3130.campus_taskboard.dto.TaskRequest;
import edu.brooklyn.cisc3130.campus_taskboard.dto.TaskResponse;
import edu.brooklyn.cisc3130.campus_taskboard.model.Task;
import edu.brooklyn.cisc3130.campus_taskboard.service.TaskService;
import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    // ---------------------------------------------------------
    // GET ALL (returns DTOs, not entities)
    // ---------------------------------------------------------
    @GetMapping
    public ResponseEntity<List<TaskResponse>> getAllTasks() {
        List<TaskResponse> responses = taskService.getAllTasks()
                .stream()
                .map(TaskResponse::fromEntity)
                .collect(Collectors.toList());
        return ResponseEntity.ok(responses);
    }

    // ---------------------------------------------------------
    // CREATE TASK (uses TaskRequest → Task → TaskResponse)
    // ---------------------------------------------------------
    @PostMapping
    public ResponseEntity<TaskResponse> createTask(
            @Valid @RequestBody TaskRequest taskRequest) {

        Task task = new Task();
        task.setTitle(taskRequest.getTitle());
        task.setDescription(taskRequest.getDescription());
        task.setCompleted(taskRequest.getCompleted() != null ? taskRequest.getCompleted() : false);
        task.setPriority(Task.Priority.valueOf(
                taskRequest.getPriority() != null ?
                        taskRequest.getPriority().toUpperCase() : "MEDIUM"));

        Task createdTask = taskService.createTask(task);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(TaskResponse.fromEntity(createdTask));
    }

    // ---------------------------------------------------------
    // GET BY ID (DTO)
    // ---------------------------------------------------------
    @GetMapping("/{id}")
    public ResponseEntity<TaskResponse> getTaskById(@PathVariable Integer id) {
        Task task = taskService.getTaskById(id);
        return ResponseEntity.ok(TaskResponse.fromEntity(task));
    }

    // ---------------------------------------------------------
    // UPDATE TASK (DTO in, DTO out)
    // ---------------------------------------------------------
    @PutMapping("/{id}")
    public ResponseEntity<TaskResponse> updateTask(
            @PathVariable Integer id,
            @Valid @RequestBody TaskRequest taskRequest) {

        Task updated = new Task();
        updated.setTitle(taskRequest.getTitle());
        updated.setDescription(taskRequest.getDescription());
        updated.setCompleted(taskRequest.getCompleted());
        updated.setPriority(Task.Priority.valueOf(taskRequest.getPriority().toUpperCase()));

        Task saved = taskService.updateTask(id, updated);
        return ResponseEntity.ok(TaskResponse.fromEntity(saved));
    }

    // ---------------------------------------------------------
    // SOFT DELETE
    // ---------------------------------------------------------
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Integer id) {
        taskService.deleteTask(id);
        return ResponseEntity.noContent().build();
    }

    // ---------------------------------------------------------
    // RESTORE TASK
    // ---------------------------------------------------------
    @PutMapping("/{id}/restore")
    public ResponseEntity<TaskResponse> restoreTask(@PathVariable Integer id) {
        Task restored = taskService.restoreTask(id);
        return ResponseEntity.ok(TaskResponse.fromEntity(restored));
    }

    // ---------------------------------------------------------
    // FILTERS (DTO versions)
    // ---------------------------------------------------------
    @GetMapping("/completed")
    public ResponseEntity<List<TaskResponse>> getCompletedTasks() {
        List<TaskResponse> responses = taskService.getCompletedTasks()
                .stream()
                .map(TaskResponse::fromEntity)
                .collect(Collectors.toList());
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/incomplete")
    public ResponseEntity<List<TaskResponse>> getIncompleteTasks() {
        List<TaskResponse> responses = taskService.getIncompleteTasks()
                .stream()
                .map(TaskResponse::fromEntity)
                .collect(Collectors.toList());
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/priority/{priority}")
    public ResponseEntity<List<TaskResponse>> getTasksByPriority(@PathVariable String priority) {
        Task.Priority p = Task.Priority.valueOf(priority.toUpperCase());
        List<TaskResponse> responses = taskService.getTasksByPriority(p)
                .stream()
                .map(TaskResponse::fromEntity)
                .collect(Collectors.toList());
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/search")
    public ResponseEntity<List<TaskResponse>> searchTasks(@RequestParam String keyword) {
        List<TaskResponse> responses = taskService.searchTasks(keyword)
                .stream()
                .map(TaskResponse::fromEntity)
                .collect(Collectors.toList());
        return ResponseEntity.ok(responses);
    }
}
