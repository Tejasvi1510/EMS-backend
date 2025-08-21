package com.taskmanager.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.taskmanager.dto.Response;
import com.taskmanager.dto.TaskRequest;
import com.taskmanager.entity.Task;
import com.taskmanager.service.TaskService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/task")
public class TaskController {
	@Autowired
	private TaskService tService;
	
	@PostMapping("/{user_id}")
	public ResponseEntity<Response<Task>> createTask(@Valid @RequestBody TaskRequest t,
			                              @PathVariable int user_id)
	{
		return ResponseEntity.ok(tService.createTask(t,user_id));
	}
	   
	@PutMapping
	public ResponseEntity<Response<Task>> updateTask(@RequestBody TaskRequest t)
	{ 
		 System.out.println("Received TaskRequest: " + t.getId() + " completed=" + t.getCompleted());
		return ResponseEntity.ok(tService.updateTask(t));
	}
	@GetMapping
	public ResponseEntity<Response<List<Task>>> getAllMyTask()
	{
		return ResponseEntity.ok(tService.getAllMyTasks());
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Response<Task>> getTaskById(@PathVariable int id)
	{
		return ResponseEntity.ok(tService.getTaskById(id));
	}
	
	@GetMapping("/status")
	public ResponseEntity<Response<List<Task>>> getTaskByStatus(@RequestParam boolean c)
	{
		return ResponseEntity.ok(tService.getAllMyTaskByCompletedStatus(c));
	}
	@GetMapping("/priority/{p}")
	public ResponseEntity<Response<List<Task>>> getTaskByPriority(@PathVariable String p)
	{
		return ResponseEntity.ok(tService.getAllMyTaskByPriority(p));
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Response<Void>> deleteTaskById(@PathVariable int id)
	{
		return ResponseEntity.ok(tService.deleteTaskById(id));
	}
	
	@GetMapping("/username/{t_id}")
	public ResponseEntity<Response<String>> getUsernamefromTask(@PathVariable int t_id)
	{
		System.out.println("USername:");
	  return ResponseEntity.ok(tService.getUsernamefromTask(t_id));
	}


	
	

}
