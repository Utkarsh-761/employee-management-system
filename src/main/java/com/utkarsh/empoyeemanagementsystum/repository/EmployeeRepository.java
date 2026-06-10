package com.utkarsh.empoyeemanagementsystum.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.utkarsh.empoyeemanagementsystum.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

}
