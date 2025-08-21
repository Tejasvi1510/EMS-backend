package com.taskmanager.service.impl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.taskmanager.dto.Response;
import com.taskmanager.dto.TaskRequest;
import com.taskmanager.entity.Task;
import com.taskmanager.entity.Users;
import com.taskmanager.enums.Priority;
import com.taskmanager.enums.Role;
import com.taskmanager.exception.NotFoundException;
import com.taskmanager.repository.TaskRepository;
import com.taskmanager.repository.UsersRepository;
import com.taskmanager.service.TaskService;
import com.taskmanager.service.UserService;

import lombok.Builder;

@Service
@Builder
public class TaskServiceImpl implements TaskService{

	@Autowired
	private TaskRepository tRepository;
	
	@Autowired
	private UsersRepository usersRepository;
	
	@Autowired
	private UserService userService;
	
	@Override
	public Response<Task> createTask(TaskRequest t,int user_id) {
		Task task=new Task();
		//retrieve user from id
		//Users user=userService.currentLoggedInUser();
		Users user=usersRepository.findById(user_id).orElseThrow(()-> new NotFoundException("user absent"));
		task.setTitle(t.getTitle());
		task.setDescription(t.getDescription());
		task.setPriority(t.getPriority());
		task.setDueDate(t.getDueDate());
		task.setCompleted(t.getCompleted());
		task.setCreatedAt(LocalDateTime.now());
		task.setUpdatedAt(LocalDateTime.now());
        task.setUser(user);
        Task savedTask=tRepository.save(task);
        
		return Response.<Task>builder()
				.statusCode(HttpStatus.OK.value())
				.message("Task Created successfully")
				.data(savedTask)
				.build();
	}

	@Override
	@Transactional
	public Response<List<Task>> getAllMyTasks() {
		Users u = userService.currentLoggedInUser();
		if(u.getRole().equals(Role.ADMIN))
		{
			List<Task> adminTasks=tRepository.findAll();
			 return Response.<List<Task>>builder()
                            .statusCode(HttpStatus.OK.value())
                            .message("All tasks retrieved")
                            .data(adminTasks)
                            .build();
		}
		List<Task> tasks = tRepository.findByUser(u, Sort.by(Sort.Direction.DESC, "id"));
		return Response.<List<Task>>builder()
				.statusCode(HttpStatus.OK.value())
				.message("All task retrieved")
				.data(tasks)
				.build();
		
	}

	@Override
	public Response<Task> getTaskById(int id) {
		Task t=tRepository.findById(id)
				.orElseThrow(()-> new NotFoundException("Task not Found"));
		
		
		return Response.<Task>builder()
				.statusCode(HttpStatus.OK.value())
				.message("Task retrieved ")
				.data(t)
				.build();
	}

	
	@Override
	 public Response<Task> updateTask(TaskRequest t) {
		System.out.println(" TaskRequest id: " + t.getId() + " completed=" + t.getCompleted()+"description "+t.getDescription());
	    Task updatedTask=tRepository.findById(t.getId())
	    		.orElseThrow(()-> new NotFoundException("Task not found"));
	    if (t.getTitle() != null) {
	        updatedTask.setTitle(t.getTitle());
	    }
	    if (t.getDescription() != null) {
	        updatedTask.setDescription(t.getDescription());
	    }
	    if (t.getDueDate() != null) {
	        updatedTask.setDueDate(t.getDueDate());
	    }
	    if (t.getPriority() != null) {
	        updatedTask.setPriority(t.getPriority());
	    }
	    updatedTask.setCompleted(t.getCompleted());
	  
	    updatedTask.setUpdatedAt(LocalDateTime.now());
	    
	    Task updated=tRepository.save(updatedTask);  
		return Response.<Task>
		                builder()
		                .statusCode(HttpStatus.OK.value())
		                .message("Task updated successfully")
		                .data(updated)
		               .build();
 	}

	@Override
	public Response<Void> deleteTaskById(int id) {
		Task t=tRepository.findById(id).
				orElseThrow(()-> new NotFoundException("Task does not exist"));
		tRepository.delete(t);
		return Response.<Void>builder()
				.statusCode(HttpStatus.OK.value())
				.message("Task deleted successfully")
				.build();
	}

	@Override
	public Response<List<Task>> getAllMyTaskByCompletedStatus(boolean c) {
		Users u=userService.currentLoggedInUser();
		 if(u.getUsername().equals("admin@gmail.com"))
		 {
			 List<Task> adminTask=tRepository.findByCompleted(c);
			 return Response.<List<Task>>builder()
						.statusCode(HttpStatus.OK.value())
						.message("Task retrieved by  status")
						.data(adminTask)
						.build();
		 }
		List<Task> tasks=tRepository.findByCompletedAndUser(c, u);
		return Response.<List<Task>>builder()
				.statusCode(HttpStatus.OK.value())
				.message("Task retrieved by  status")
				.data(tasks)
				.build();
		                          
	}

	@Override
	public Response<List<Task>> getAllMyTaskByPriority(String p) {
		Users u=userService.currentLoggedInUser();
		Priority priority=Priority.valueOf(p.toUpperCase());
		 if(u.getUsername().equals("admin@gmail.com"))
		 {
			 List<Task> adminTask=tRepository.findByPriority(priority);
			 return Response.<List<Task>>builder()
				        .statusCode(HttpStatus.OK.value())
				        .message("Task retrieved by status")
				        .data(adminTask)
				       .build();
		 }
		
		
		List<Task> tasks=tRepository.findByPriorityAndUser(priority, u, Sort.by(Sort.Direction.DESC,"id"));
		return Response.<List<Task>>builder()
				        .statusCode(HttpStatus.OK.value())
				        .message("Task retrieved by status")
				        .data(tasks)
				       .build();
	}

	// get username from task table using task_id
	public Response<String> getUsernamefromTask(int task_id)
	{
		Users user=tRepository.findUserByTaskId(task_id);
		System.out.println(user.getId());
		String username=usersRepository.findUsernameById(user.getId());
		System.out.println(username);
		return Response.<String>builder()
				 .statusCode(HttpStatus.OK.value())
				.message("username retrieved successfully")
				.data(username)
				.build();
	}
	
	
}
