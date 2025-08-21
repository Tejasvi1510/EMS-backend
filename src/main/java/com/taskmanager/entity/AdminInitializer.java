package com.taskmanager.entity;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

import com.taskmanager.enums.Role;
import com.taskmanager.repository.UsersRepository;

@Component
public class AdminInitializer implements CommandLineRunner{

	@Autowired
     UsersRepository usersRepository;
	
	@Autowired
	BCryptPasswordEncoder bEncoder;
	
	@Override
	public void run(String... args) throws Exception {
		boolean adminExists=usersRepository.existsByRole(Role.ADMIN);
		 if(!adminExists)
		 {
			 Users admin=new Users();
			 admin.setUsername("admin@gmail.com");
			 admin.setPassword(bEncoder.encode("123456"));
			 admin.setRole(Role.ADMIN);
			 admin.setCreatedAt(LocalDateTime.now());
			 admin.setUpdatedAt(LocalDateTime.now());
			  usersRepository.save(admin);
		 }
		 else
		 {
			  System.out.println(" Admin already exists.");
		 }
		
	}

}
