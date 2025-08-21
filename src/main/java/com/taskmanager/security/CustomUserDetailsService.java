package com.taskmanager.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.taskmanager.entity.Users;
import com.taskmanager.exception.NotFoundException;
import com.taskmanager.repository.UsersRepository;

import lombok.Builder;

@Service
@Builder
public class CustomUserDetailsService implements UserDetailsService{

	@Autowired
	private UsersRepository usersRepository;
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		
		Users user=usersRepository.findByUsername(username)
				 .orElseThrow(()-> new NotFoundException("User not found"));
	
		
		return AuthUser.builder()
				.users(user)
				.build();
	}
	

}
