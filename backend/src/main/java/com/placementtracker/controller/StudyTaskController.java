
package com.placementtracker.controller;

import com.placementtracker.entity.StudyTask;
import com.placementtracker.service.StudyTaskService;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class StudyTaskController {

    private final StudyTaskService studyTaskService;

    public StudyTaskController(StudyTaskService studyTaskService) {
        this.studyTaskService = studyTaskService;
    }

    // Get all tasks
    @GetMapping
    public List<StudyTask> getAllTasks() {
        return studyTaskService.getAllTasks();
    }

    // Create a new task
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public StudyTask createTask(@Valid @RequestBody StudyTask task) {
        return studyTaskService.createTask(
                task.getTitle(),
                task.getTopic(),
                task.getDueDate());
    }

    // Get task by ID
    @GetMapping("/{id}")
    public StudyTask getTaskById(@PathVariable Long id) {
        return studyTaskService.getTaskById(id);
    }

    // Update an existing task
    @PutMapping("/{id}")
    public StudyTask updateTask(
            @PathVariable Long id,
            @Valid @RequestBody StudyTask task) {

        return studyTaskService.updateTask(
                id,
                task.getTitle(),
                task.getTopic(),
                task.getDueDate(),
                task.isCompleted());
    }

    // Delete a task
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteTask(@PathVariable Long id) {
        studyTaskService.deleteTask(id);
    }
}
