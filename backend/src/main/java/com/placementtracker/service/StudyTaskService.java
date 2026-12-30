
package com.placementtracker.service;

import com.placementtracker.entity.StudyTask;
import com.placementtracker.exception.TaskNotFoundException;
import com.placementtracker.repository.StudyTaskRepository;
import org.springframework.stereotype.Service;
import com.placementtracker.exception.TaskNotFoundException;

import java.util.List;

import java.time.LocalDate;

@Service
public class StudyTaskService {

    private final StudyTaskRepository studyTaskRepository;

    public StudyTaskService(StudyTaskRepository studyTaskRepository) {
        this.studyTaskRepository = studyTaskRepository;
    }

    public StudyTask createTask(String title, String topic, LocalDate dueDate) {

        // 1. Validate title
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Task title cannot be empty");
        }

        // 2. Create StudyTask object
        StudyTask task = new StudyTask(title, topic, dueDate);

        // 3. Save task in database
        StudyTask savedTask = studyTaskRepository.save(task);

        // 4. Return saved task
        return savedTask;
    }

    // return the list of all the tasks in the database
    public List<StudyTask> getAllTasks() {
        return studyTaskRepository.findAll();
    }

    public StudyTask getTaskById(Long id) {
        return studyTaskRepository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException(
                        "Task not found with id: " + id));
    }

    public StudyTask updateTask(Long id, String title, String topic,
            LocalDate dueDate, boolean completed) {

        StudyTask task = getTaskById(id);

        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Task title cannot be empty");
        }

        task.setTitle(title);
        task.setTopic(topic);
        task.setDueDate(dueDate);
        task.setCompleted(completed);

        return studyTaskRepository.save(task);
    }

    public void deleteTask(Long id) {
        StudyTask task = getTaskById(id);
        studyTaskRepository.delete(task);
    }

}
