package com.taskmanager.dto;

import java.time.LocalDate;

import com.taskmanager.enums.Priority;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class TaskRequest {
	
	private int id;
	@NotBlank(message = "Tilte can not be empty")
	@Size(max=200,message = "Title should be less than 200 chaaracters")
	private String title;
	
	@Size(max=500,message = "Description should be less than 500 chaaracters")
	private String description;
	
	@NotNull(message = "completed status is required")
	private Boolean completed;
	
	@NotNull(message = "priority can't be null")
	private Priority priority;
	
	@FutureOrPresent(message = "Duedate must be today or future")
	private LocalDate dueDate;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Boolean getCompleted() {
		return completed;
	}

	public void setCompleted(Boolean completed) {
		this.completed = completed;
	}

	public Priority getPriority() {
		return priority;
	}

	public void setPriority(Priority priority) {
		this.priority = priority;
	}

	public LocalDate getDueDate() {
		return dueDate;
	}

	public void setDueDate(LocalDate dueDate) {
		this.dueDate = dueDate;
	}
	
	
	
	
	

}
