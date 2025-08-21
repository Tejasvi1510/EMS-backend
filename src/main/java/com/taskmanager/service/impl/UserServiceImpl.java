package com.taskmanager.service.impl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.taskmanager.dto.Response;
import com.taskmanager.dto.UserRequest;
import com.taskmanager.entity.Users;
import com.taskmanager.enums.Role;
import com.taskmanager.exception.BadRequestException;
import com.taskmanager.exception.NotFoundException;
import com.taskmanager.repository.UsersRepository;
import com.taskmanager.security.JwtUtils;
import com.taskmanager.service.UserService;

import lombok.Builder;

@Service
@Builder
public class UserServiceImpl implements UserService{

	@Autowired
	private UsersRepository repository;
	
	@Autowired
	private JwtUtils jwtUtils;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	@Override
	public Response<?> signup(UserRequest userRequest) {
		 Optional<Users> user=repository.findByUsername(userRequest.getUsername());
		  if(user.isPresent())
		  {
			  throw new BadRequestException("User alredy exists");
		  }
		  Users u=new Users();
		  u.setUsername(userRequest.getUsername());
		  u.setPassword(passwordEncoder.encode(userRequest.getPassword()));
		  u.setRole(Role.USER);
		  u.setCreatedAt(LocalDateTime.now());
		  u.setUpdatedAt(LocalDateTime.now());
		  
		  repository.save(u);
		  
		return Response.builder()
				.statusCode(HttpStatus.OK.value())
				.message("user registered successfully")
				.build();
				
	}

	@Override
	public Response<?> login(UserRequest userRequest) {
	 Users user=repository.findByUsername(userRequest.getUsername())
				.orElseThrow(()-> new NotFoundException("User not found"));
		if(!passwordEncoder.matches(userRequest.getPassword(), user.getPassword()))
		{
			throw new BadRequestException("Wrong Password");
		}
		String jwt=jwtUtils.generateToken(user.getUsername());
		
		return Response.builder()
				.statusCode(HttpStatus.OK.value())
				.message("Login successfull")
				.data(jwt)
				.build();
	}
	public Response<?> findId(String username)
	{
		Integer id=repository.findIdByUsername(username);
		return Response.builder()
				       .statusCode(HttpStatus.OK.value())
				       .message("retrieved id ")
				       .data(id)
				       .build();
	}
	

	@Override
	public Users currentLoggedInUser() {
		String user=SecurityContextHolder.getContext().getAuthentication().getName();
		return repository.findByUsername(user)
				.orElseThrow(()-> new NotFoundException("user not found"));
	}
	
	//get all users
	public Response<List<Users>> getAllUsers()
	{
		List<Users> allUsers=repository.findAll();
		return Response.<List<Users>>builder()
				       .statusCode(HttpStatus.OK.value())
				       .message("retirved all users")
				       .data(allUsers)
				       .build();
	}

}
