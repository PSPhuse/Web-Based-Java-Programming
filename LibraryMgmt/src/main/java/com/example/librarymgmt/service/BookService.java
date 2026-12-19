package com.example.librarymgmt.service;

import java.util.List;

import com.example.librarymgmt.entity.Book;

public interface BookService {

	public void AddBook(Book book);
	
	public List<Book> GetAll();
	
	public Book getByID(Integer id);
	
	public int updateById(Integer id);
	
	public int deleteById(Integer id);
}
