package com.taskmanager.entity;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.hibernate.type.TrueFalseConverter;

import com.taskmanager.enums.Role;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.NotBlank;

@Entity
public class Users {

	 @Id
	 @GeneratedValue(strategy = GenerationType.AUTO)
	 private int id;
	 @Column(unique = true,nullable = false)
	 private String username;
	 
	 @Column(nullable = false)
	 @NotBlank(message="Password can not be blank")
	 private String password;
	 @Enumerated(EnumType.STRING)
	 private Role role;
	 private LocalDateTime createdAt;
	 private LocalDateTime updatedAt;
	 @OneToMany(mappedBy = "user",cascade = CascadeType.ALL,orphanRemoval = true)
	 private List<Task> tasks = new ArrayList<>();
	 
	 
	public Users() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Users(int id, String username, String password, Role role, LocalDateTime createdAt, LocalDateTime updatedAt,
			List<Task> tasks) {
		super();
		this.id = id;
		this.username = username;
		this.password = password;
		this.role = role;
		this.createdAt = createdAt;
		this.updatedAt = updatedAt;
		this.tasks = tasks;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public Role getRole() {
		return role;
	}
	public void setRole(Role role) {
		this.role = role;
	}
	public LocalDateTime getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
	public LocalDateTime getUpdatedAt() {
		return updatedAt;
	}
	public void setUpdatedAt(LocalDateTime updatedAt) {
		this.updatedAt = updatedAt;
	}
	public List<Task> getTasks() {
		return tasks;
	}
	public void setTasks(List<Task> tasks) {
		this.tasks = tasks;
	}
	 
	 
	 
	 
}
