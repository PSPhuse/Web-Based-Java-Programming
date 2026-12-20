package com.example.employeemgmt.repo;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.employeemgmt.entity.Employee;
import com.example.employeemgmt.service.EmployeeService;

import jakarta.transaction.Transactional;

@Service
public class EmployeeServiceImpl implements EmployeeService{
	
	@Autowired
	private EmployeeRepo theEmployee;     //---------->Field Dependency Injuction
	
	@Override
	@Transactional
	public void addEmployee(Employee emp)
	{
		theEmployee.save(emp);
	}

	@Override
	public List<Employee> getAll() {
		return theEmployee.findAll();
		 
	}

	@Override
	public Optional<Employee> getById(Integer id) {
		return theEmployee.findById(id);
	}

	@Override
	@Transactional
	public void updateById(Employee e) {
		theEmployee.save(e);
		
	}

	@Override
	public void deleteById(Integer id) {
		theEmployee.deleteById(id);
	}

	@Override
	public List<Employee> findByLastName(String s) {
		
		return theEmployee.findBylName(s);
	}

	

}
