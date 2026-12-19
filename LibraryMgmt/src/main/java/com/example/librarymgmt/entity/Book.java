package com.example.librarymgmt.entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity                  //-------Refer to Create the Database table name and create the fild according to the class properties;
@Data   //------->Lombok annotation use to create the getter and setter
@AllArgsConstructor         //------>Create the Constructor with all arguments
@NoArgsConstructor          //------>Create the Constructor with no arguments
public class Book {
	//id, title, author, isbn, publishedDate. 
	@Id          //---------->refer the field as primary key
	@GeneratedValue(strategy = GenerationType.IDENTITY)           //--------->create the field as auto increment
	private Integer bookId;
	
	private String bookTitle;
	private String bookAuthor;
	private LocalDate publishedDate;
	
	
	/*         //------->to create table automatically need to connect the hibernate with database with following  settings
	 *         //------->it is written in application.properties
	 spring.datasource.url=jdbc:mysql://localhost:3306/"DataBase Name"
	 spring.datasource.name="UserName"
	 spring.datasource.password="Password of"

	spring.jpa.hibernate.ddl-auto=update       //----------->need to create the table 
												//---->update -- use when we change in database it update only changed fields
												///           -- it also create the table if it is not exist in database
												//--->create -- it create the table every time and override the data when we made changes in appliction
	 
	*/
	
}
