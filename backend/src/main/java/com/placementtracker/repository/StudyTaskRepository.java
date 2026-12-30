package com.placementtracker.repository;

import com.placementtracker.entity.StudyTask;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudyTaskRepository
        extends JpaRepository<StudyTask, Long> {

}
