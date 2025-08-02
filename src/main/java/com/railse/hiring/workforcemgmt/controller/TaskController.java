package com.railse.hiring.workforcemgmt.controller;

import com.railse.hiring.workforcemgmt.dto.TaskCreateRequest;
import com.railse.hiring.workforcemgmt.model.TaskManagement;
import com.railse.hiring.workforcemgmt.model.enums.TaskStatus;
import com.railse.hiring.workforcemgmt.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    @Autowired
    private TaskRepository taskRepository;

    @PostMapping
    public TaskManagement createTask(@RequestBody TaskCreateRequest request) {
        // Cancel existing tasks for the same reference
        List<TaskManagement> existing = taskRepository
            .findByReferenceIdAndReferenceType(request.getReferenceId(), request.getReferenceType());

        for (TaskManagement task : existing) {
            if (task.getStatus() == TaskStatus.ACTIVE) {
                task.setStatus(TaskStatus.CANCELLED);
            }
        }

        // Create new task
        TaskManagement newTask = new TaskManagement();
        newTask.setAssigneeId(request.getAssigneeId());
        newTask.setReferenceId(request.getReferenceId());
        newTask.setReferenceType(request.getReferenceType());
        newTask.setTask(request.getTask());
        newTask.setTaskDeadlineTime(request.getTaskDeadlineTime());
        newTask.setPriority(request.getPriority());
        newTask.setStatus(TaskStatus.ACTIVE);

        newTask.getActivityLog().add("Task created");
        taskRepository.save(newTask);
        return newTask;
    }
}

@GetMapping
    public List<TaskManagement> getTasksByDateRange(@RequestParam long startDate, @RequestParam long endDate) {
        return taskRepository.findAll().stream()
            .filter(task -> task.getStatus() != TaskStatus.CANCELLED)
            .filter(task -> task.getTaskDeadlineTime() >= startDate && task.getTaskDeadlineTime() <= endDate)
            .collect(java.util.stream.Collectors.toList());
    }

@GetMapping("/smart-view")
    public List<TaskManagement> getSmartDailyView(@RequestParam long startDate, @RequestParam long endDate) {
        return taskRepository.findAll().stream()
            .filter(task -> task.getStatus() == TaskStatus.ACTIVE)
            .filter(task -> 
                (task.getTaskDeadlineTime() >= startDate && task.getTaskDeadlineTime() <= endDate) ||
                (task.getTaskDeadlineTime() < startDate)
            )
            .collect(java.util.stream.Collectors.toList());
    }

@PatchMapping("/{id}/priority")
    public TaskManagement updateTaskPriority(@PathVariable Long id, @RequestParam Priority priority) {
        TaskManagement task = taskRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Task not found"));
        task.setPriority(priority);
        return task;
    }

    @GetMapping("/priority/{priority}")
    public List<TaskManagement> getTasksByPriority(@PathVariable Priority priority) {
        return taskRepository.findAll().stream()
            .filter(task -> task.getPriority() == priority)
            .collect(java.util.stream.Collectors.toList());
    }

@PostMapping("/{id}/comment")
    public TaskManagement addComment(@PathVariable Long id, @RequestBody String comment) {
        TaskManagement task = taskRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Task not found"));
        task.getComments().add(comment);
        task.getActivityLog().add("Comment added: " + comment);
        return task;
    }

    @GetMapping("/{id}")
    public TaskManagement getTaskDetails(@PathVariable Long id) {
        return taskRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Task not found"));
    }