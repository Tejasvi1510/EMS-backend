package com.taskmanager.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.taskmanager.dto.Response;
import com.taskmanager.dto.UserRequest;
import com.taskmanager.entity.Users;
import com.taskmanager.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/auth")
public class UserController {
    
	@Autowired
	private UserService userService;
	
	@PostMapping("/signup")
	public ResponseEntity<Response<?>> signup(@Valid @RequestBody UserRequest userRequest)
	{
	   Response res=userService.signup(userRequest);
	   return new ResponseEntity(res, HttpStatus.OK);
	}
	
	@PostMapping("/login")
	public ResponseEntity<Response<?>> login(@Valid @RequestBody UserRequest request)
	{
		return  ResponseEntity.ok(userService.login(request));
	}
	@GetMapping("/currentUser")
	public ResponseEntity<Users> currentUSer()
	{
		 return ResponseEntity.ok(userService.currentLoggedInUser());
	}
	//get all users
	@GetMapping("/getAllUsers")
	public ResponseEntity<Response<List<Users>>> getAllUsers()
	{
		return ResponseEntity.ok(userService.getAllUsers());
	}
	//get id by username
    @GetMapping("/{username}")
    public ResponseEntity<Response<?>> getIdByusername(@PathVariable String username)
    {
    	return ResponseEntity.ok(userService.findId(username));
    }
	
}
