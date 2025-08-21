package com.ems.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ems.exception.ResourceNotFoundException;
import com.ems.model.Employee;
import com.ems.repository.EmployeeRepository;

@Service
public class EmployeeServiceImpl implements EmployeeService{

	@Autowired
	private EmployeeRepository eRepository;
	
	@Override
	public Employee addEmp(Employee e) {
		
		return eRepository.save(e);
	}

	@Override
	public List<Employee> getAllEmp() {
		// TODO Auto-generated method stub
		return eRepository.findAll();
	}

	@Override
	public Employee getEmpById(int id) {
		 return eRepository.findById(id)
	                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id: " + id));
		
	}

	@Override
	public Employee updateEmp(int id, Employee e) {
		Employee emp=eRepository.findById(id).orElse(null);
		if(emp==null)
		{
			throw new ResourceNotFoundException("Employee not found with id: " + id);
		}
		else
		{
			emp.setFirstName(e.getFirstName());
			emp.setLastName(e.getLastName());
			emp.setEmailId(e.getEmailId());
		}
	   Employee updatedEmp=eRepository.save(emp);
	   return updatedEmp;
	}

	@Override
	public void deleteEmp(int id) {
		Employee e=eRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id: " + id));
		eRepository.delete(e);
		
	}

}
