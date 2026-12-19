package com.example.librarymgmt.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.librarymgmt.entity.Book;
import com.example.librarymgmt.repo.BookRepo;

@Service
public class BookServiceImpl implements BookService {

	BookRepo theBookRepo;
	
	public BookServiceImpl(BookRepo theBookRepo)
	{
		this.theBookRepo = theBookRepo;
	}

	@Override
	public void AddBook(Book book) {
		theBookRepo.save(book);
	}

	@Override
	public List<Book> GetAll() {
		return theBookRepo.getAllBook();
	}

	@Override
	public Book getByID(Integer id) {
		return theBookRepo.getById(id);
	}

	@Override
	public int updateById(Integer id) {
		return theBookRepo.updateBookTitle(id, null);
	}

	@Override
	public int deleteById(Integer id) {
		return theBookRepo.deleteBookById(id);
	}
	
	
}
