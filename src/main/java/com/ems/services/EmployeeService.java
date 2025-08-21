package com.ems.services;

import java.util.List;

import com.ems.model.Employee;

public interface EmployeeService {
   public Employee addEmp(Employee e);
   public List<Employee> getAllEmp();
   public Employee getEmpById(int id);
   public Employee updateEmp(int id,Employee e);
   public void deleteEmp(int id);
}
