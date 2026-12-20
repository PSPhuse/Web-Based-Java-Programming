
package com.example.employeemgmt.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.employeemgmt.entity.Employee;
import com.example.employeemgmt.service.EmployeeService;

@RestController
@RequestMapping("/emp/v1")
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    @PostMapping("/employees")
    public String insertEmployee(@RequestBody Employee emp) {

        System.out.println("First Name: " + emp.getFName());
        System.out.println("Last Name: " + emp.getLName());
        System.out.println("Department: " + emp.getDeptName());
        System.out.println("Salary: " + emp.getSalary());
        System.out.println("Join Date: " + emp.getJoinDate());

        service.addEmployee(emp);

        return "Record Added Successfully";
    }

    @GetMapping("/employees")
    public List<Employee> getAllEmployee() {
        return service.getAll();
    }

    @GetMapping("/employees/{id}")
    public Optional<Employee> getByIdEmployee(@PathVariable Integer id) {
        return service.getById(id);
    }

    @PutMapping("/employees/{id}")
    public String updateEmployee(
            @PathVariable Integer id,
            @RequestBody Employee emp) {

        service.updateById(emp);
        return "Record Updated...!";
    }
    
    @DeleteMapping("/employees/{id}")
    public String deleteEmployee(@PathVariable Integer id)
    {
    	service.deleteById(id);
    	return "Record deleted...!";
    }
    
    @GetMapping("/employees/last/{s}")
    public List<Employee> findLastName(@PathVariable String s)
    {
    	return service.findByLastName(s);
    }
}
