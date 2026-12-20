package com.example.employeemgmt;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class EmployeeMgmtWithJpaApplication {

	public static void main(String[] args) {
		SpringApplication.run(EmployeeMgmtWithJpaApplication.class, args);
		System.out.println("Hello");
	}

}
