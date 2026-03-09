package com.Task.Task.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Task.Task.entities.Task;

@Repository
public interface TaskRepository extends JpaRepository<Task, Integer> {

}
