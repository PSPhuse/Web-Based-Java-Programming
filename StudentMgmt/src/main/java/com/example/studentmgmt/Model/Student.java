package com.example.studentmgmt.Model;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Student {

	private int sid;
	private String sName;
	private String sEmail;
	private String course;
	private LocalDate enrollmentDate;
}
