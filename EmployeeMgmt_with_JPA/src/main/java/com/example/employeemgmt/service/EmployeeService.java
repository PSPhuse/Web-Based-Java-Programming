package com.example.employeemgmt.service;

import java.util.List;
import java.util.Optional;

import com.example.employeemgmt.entity.Employee;


public interface EmployeeService {

	public void addEmployee(Employee emp);
	
	public List<Employee> getAll();
	
	public Optional<Employee> getById(Integer id);
	
	public void updateById(Employee e);
	
	public void deleteById(Integer id);
	
	public List<Employee> findByLastName(String s);
}
