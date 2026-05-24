package edu.brooklyn.cisc3130.campus_taskboard.service;

import edu.brooklyn.cisc3130.campus_taskboard.exception.TaskNotFoundException;
import edu.brooklyn.cisc3130.campus_taskboard.model.Task;
import edu.brooklyn.cisc3130.campus_taskboard.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    // ---------------------------------------------------------
    // CREATE
    // ---------------------------------------------------------
    public Task createTask(Task task) {
        return taskRepository.save(task);
    }

    // ---------------------------------------------------------
    // GET BY ID (throws exception if not found)
    // ---------------------------------------------------------
    public Task getTaskById(Integer id) {
        return taskRepository.findById(id)
                .filter(t -> !t.getDeleted())
                .orElseThrow(() -> new TaskNotFoundException(id));
    }

    // ---------------------------------------------------------
    // GET ALL ACTIVE (non-deleted)
    // ---------------------------------------------------------
    public List<Task> getAllTasks() {
        return taskRepository.findByDeletedFalse();
    }

    // ---------------------------------------------------------
    // UPDATE
    // ---------------------------------------------------------
    public Task updateTask(Integer id, Task updatedTask) {
        Task existing = getTaskById(id);

        existing.setTitle(updatedTask.getTitle());
        existing.setDescription(updatedTask.getDescription());
        existing.setCompleted(updatedTask.getCompleted());
        existing.setPriority(updatedTask.getPriority());

        return taskRepository.save(existing);
    }

    // ---------------------------------------------------------
    // SOFT DELETE
    // ---------------------------------------------------------
    public void deleteTask(Integer id) {
        Task task = getTaskById(id);
        task.setDeleted(true);
        taskRepository.save(task);
    }

    // ---------------------------------------------------------
    // RESTORE
    // ---------------------------------------------------------
    public Task restoreTask(Integer id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException(id));

        task.setDeleted(false);
        return taskRepository.save(task);
    }

    // ---------------------------------------------------------
    // FILTERS
    // ---------------------------------------------------------
    public List<Task> getCompletedTasks() {
        return taskRepository.findByCompletedTrueAndDeletedFalse();
    }

    public List<Task> getIncompleteTasks() {
        return taskRepository.findByCompletedFalseAndDeletedFalse();
    }

    public List<Task> getTasksByPriority(Task.Priority priority) {
        return taskRepository.findByPriorityAndDeletedFalse(priority);
    }

    public List<Task> searchTasks(String keyword) {
        return taskRepository.searchActiveTasks(keyword);
    }
}
