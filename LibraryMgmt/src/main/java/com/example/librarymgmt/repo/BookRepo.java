package com.example.librarymgmt.repo;

import java.util.List;

import com.example.librarymgmt.entity.Book;

public interface BookRepo {
	
	public void save(Book book);
	
	public List<Book> getAllBook();
	
	public Book getById(Integer id);
	
	public int updateBookTitle(Integer id, String newTitle);
	
	public int deleteBookById(Integer id);
}
