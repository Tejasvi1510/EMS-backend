package com.taskmanager.repository;

import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.taskmanager.entity.Task;
import com.taskmanager.entity.Users;
import com.taskmanager.enums.Priority;

public interface TaskRepository extends JpaRepository<Task, Integer>{
         List<Task> findByUser(Users user,Sort sort);
         List<Task> findByCompletedAndUser(boolean completed,Users u);
         List<Task> findByPriorityAndUser(Priority p,Users u,Sort sort);
         
         List<Task> findByCompleted(boolean completed);
         List<Task> findByPriority(Priority p);
         
         
         @Query("SELECT t.user FROM Task t WHERE t.id = :taskId")
         Users findUserByTaskId(@Param("taskId") int taskId);
         
}
