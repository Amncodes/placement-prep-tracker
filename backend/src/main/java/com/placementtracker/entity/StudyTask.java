package com.placementtracker.entity;

import jakarta.persistence.Entity;

import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Column;
import java.time.LocalDate;
import java.time.LocalDateTime;
import jakarta.persistence.PrePersist;

@Entity // It tells JPA that this Java class represents a database entity
        // Hibernate will use it to map the class to a database table.
        // entity needs primary key,so we will add @id
public class StudyTask {
    @Id // primary key for the entity
    @GeneratedValue(strategy = GenerationType.IDENTITY) // use database id generation
    private Long id;
    @Column(nullable = false, length = 150)
    private String title;
    @Column(length = 100)
    private String topic;
    private LocalDate dueDate;
    @Column(nullable = false)
    private boolean completed = false;
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }

    public StudyTask() {
    }

    public StudyTask(String title, String topic, LocalDate dueDate) {
        this.title = title;
        this.topic = topic;
        this.dueDate = dueDate;

    }

    // getters and setters
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getTopic() {
        return topic;
    }

    public void setTopic(String topic) {
        this.topic = topic;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

}

// When a new StudyTask object is saved for the first time:
// 1. Hibernate prepares to insert the record.
// 2. @PrePersist triggers.
// 3. onCreate() executes.
// 4. createdAt receives the current date and time.
// 5. Hibernate inserts the record into PostgreSQL.