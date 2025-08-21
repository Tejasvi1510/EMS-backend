package com.taskmanager.service;

import java.util.List;

import com.taskmanager.dto.Response;
import com.taskmanager.dto.UserRequest;
import com.taskmanager.entity.Users;

public interface UserService {
     public Response<?> signup(UserRequest userRequest);
     public Response<?> login(UserRequest userRequest);
     public Users currentLoggedInUser();
     public Response<List<Users>> getAllUsers();
     Response<?> findId(String username);
}
