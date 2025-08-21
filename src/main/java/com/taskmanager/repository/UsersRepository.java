package com.taskmanager.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.taskmanager.entity.Users;
import com.taskmanager.enums.Role;

public interface UsersRepository extends JpaRepository<Users, Integer>{
	
	Optional<Users> findByUsername(String username);
	Boolean existsByRole(Role r);
	
	@Query("SELECT u.username FROM Users u WHERE u.id = :userId")
	String findUsernameById(@Param("userId") int userId);
      
	 @Query("SELECT u.id FROM Users u WHERE u.username = :username")
	    Integer findIdByUsername(@Param("username") String username);

}
