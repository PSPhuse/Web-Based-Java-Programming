package com.example.studentmgmt.controller;

import com.example.studentmgmt.StudentMgmtApplication;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.studentmgmt.Model.Student;

@RestController
@RequestMapping("/api/students")
public class StudentController {

	private final StudentMgmtApplication studentMgmtApplication;
	List<Student> lstStd = new ArrayList<Student>();

	StudentController(StudentMgmtApplication studentMgmtApplication) {
		this.studentMgmtApplication = studentMgmtApplication;
	}
	//Fetch All the Records
	@GetMapping
	public List<Student> getAllStd()
	{
		lstStd.add(new Student(101,"Sample-1","sample1@gmail.com","AC",LocalDate.now()));
		lstStd.add(new Student(102,"Sample-2","sample2@gmail.com","BDA",LocalDate.now()));
		lstStd.add(new Student(103,"Sample-3","sample3@gmail.com","ESD",LocalDate.now()));
		
		return lstStd;       //return JSON Array
	}
	//Fetch Specific Record by ID 
	@GetMapping("{id}")
	public Student getStudent(@PathVariable("id") int sId)
	{
		for(Student std : lstStd)
		{
			if(sId == std.getSid())
				return std;          //return JSON Object
		}
		return null;
	}
	//Add new Student Record
	@PostMapping
	public Student insertStudent(@RequestBody Student std)
	{
		lstStd.add(std);
		return std;
	}
	//Update the Student Records
	@PutMapping("{id}")
	public Student updateStudent(@PathVariable("id") int sId,@RequestBody Student std)
	{
		int i = 0;
		for(Student obj : lstStd)
		{
			if(sId == obj.getSid())
			{
				lstStd.set(i, std);
				return std;
			}
			i++;
		}
		return null;	
	}
	//Delete record
	@DeleteMapping("{id}")
	public String deleteStudent(@PathVariable("id") int sId)
	{
		for(Student std : lstStd)
		{
			if(sId == std.getSid())
			{
				lstStd.remove(std);
				return "Record Deleted Successfully";
			}
		}
		return "Record Deleted Successfully";
	}
	
	@GetMapping("/co/{course}")
	public Student getByCourse(@PathVariable("course") String c1)
	{
		for(Student std : lstStd)
		{
			if(c1.equalsIgnoreCase(std.getCourse()))
			{
				return std;
			}
		}
		return null;
	}
	
	
	@GetMapping("/msg")
	public String message()
	{
		return "This is an Spring boot Application";
	}
}
