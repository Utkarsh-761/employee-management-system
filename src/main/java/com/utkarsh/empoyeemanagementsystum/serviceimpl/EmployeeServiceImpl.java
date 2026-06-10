package com.utkarsh.empoyeemanagementsystum.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.utkarsh.empoyeemanagementsystum.entity.Employee;
import com.utkarsh.empoyeemanagementsystum.exception.ResourceNotFoundException;
import com.utkarsh.empoyeemanagementsystum.repository.EmployeeRepository;
import com.utkarsh.empoyeemanagementsystum.service.EmployeeService;

@Service
public class EmployeeServiceImpl implements EmployeeService{
	
	@Autowired
private EmployeeRepository employeeRepository;
	
	@Override
	public Employee saveEmployee(Employee employee) {
		return employeeRepository.save(employee);
	}
	
	@Override
	public List<Employee> getAllEmployees(){
		return employeeRepository.findAll();
	}
	
	@Override
	public Employee getEmployeeById(Long id) {
		return employeeRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Employee not found with id :"+ id));
	}
	
	@Override
	public Employee updateEmployee(Employee employee,Long id) {
		
		Employee existingEmployee = employeeRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Employee not found with id :"+ id));
		
		existingEmployee.setName(employee.getName());
		existingEmployee.setEmail(employee.getEmail());
		existingEmployee.setDepartment(employee.getDepartment());
		existingEmployee.setSalary(employee.getSalary());
		
		return employeeRepository.save(existingEmployee);
	}
	
	@Override
	public void deleteEmployee(Long id) {
		employeeRepository.deleteById(id);
	}
	
	
}
