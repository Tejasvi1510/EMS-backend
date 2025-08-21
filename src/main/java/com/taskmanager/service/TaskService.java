package com.taskmanager.service;

import java.util.List;

import com.taskmanager.dto.Response;
import com.taskmanager.dto.TaskRequest;
import com.taskmanager.entity.Task;
import com.taskmanager.enums.Priority;

public interface TaskService {

	public Response<Task> createTask(TaskRequest t,int user_id);
	public Response<List<Task>> getAllMyTasks();
	public Response<Task> getTaskById(int id);
	public Response<Task> updateTask(TaskRequest t);
	public Response<Void> deleteTaskById(int id);
	public Response<List<Task>> getAllMyTaskByCompletedStatus(boolean c);
	public Response<List<Task>> getAllMyTaskByPriority(String p);
	Response<String> getUsernamefromTask(int task_id);
	
}
