package com.ems.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ems.exception.ResourceNotFoundException;
import com.ems.model.Employee;
import com.ems.services.EmployeeService;

@RestController
@RequestMapping("/api/v1")
@CrossOrigin("*")
public class EmployeeController {
	
	@Autowired
	private EmployeeService eService;
	
	@PostMapping("/employees")
	public Employee createEmp(@RequestBody Employee e)
	{
		 return eService.addEmp(e);
	}
	
	@GetMapping("/employees")
	public List<Employee> getAllEmp()
	{
		return eService.getAllEmp();
	}
	//get single emp
	@GetMapping("/employees/{id}")
	public Employee getEmpById(@PathVariable int id)
	{
		return eService.getEmpById(id);
		   
	}
	 //update emp
	@PutMapping("/employees/{id}")
	 public Employee updateEmp(@PathVariable int id,@RequestBody Employee e)
	 {
		 return eService.updateEmp(id, e);
	 }
	//delete emp
	@DeleteMapping("/employees/{id}")
	public ResponseEntity<Map<String,String>> deleteEmp(@PathVariable int id)
	{
		eService.deleteEmp(id);
		Map<String, String> response=new HashMap<>();
		response.put("message", "Employee deleted with id : "+id);
		return ResponseEntity.ok(response);
	}
	
	
	

}
