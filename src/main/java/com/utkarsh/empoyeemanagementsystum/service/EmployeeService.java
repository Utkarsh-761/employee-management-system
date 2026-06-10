package com.utkarsh.empoyeemanagementsystum.service;

import java.util.List;

import com.utkarsh.empoyeemanagementsystum.entity.Employee;

public interface EmployeeService {
	Employee saveEmployee(Employee employee);
	
	List<Employee> getAllEmployees();
	
	Employee getEmployeeById(Long id);
	
	Employee updateEmployee(Employee employee,Long id);
	void deleteEmployee(Long id);
	

}
