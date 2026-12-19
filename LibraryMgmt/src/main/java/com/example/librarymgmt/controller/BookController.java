package com.example.librarymgmt.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.librarymgmt.entity.Book;
import com.example.librarymgmt.service.BookService;

@RestController
@RequestMapping("/lib/v1")
public class BookController {

	BookService theBookService;
	
	public BookController(BookService theBookService)
	{
		this.theBookService = theBookService;
	}
	@PostMapping("/books")
	public String AddBookRec(@RequestBody Book bk)
	{
		theBookService.AddBook(bk);
		return "Book Record Added SuccessFully....";
	}
	
	@GetMapping("/books")
	public List<Book> GetAllBooks()
	{
		return theBookService.GetAll();
	}
	
	@GetMapping("/books/{id}")
	public Book getByIdBook(@PathVariable Integer id)
	{
		return theBookService.getByID(id);
	}
	
	@PutMapping("books/{id}")
	public String updateById(@PathVariable Integer id,@RequestBody Book bk)
	{
		theBookService.updateById(id);
		return "Book Title Updated";
	}
	
	@DeleteMapping("books/{id}")
	public String deleteById(@PathVariable Integer id)
	{
		theBookService.deleteById(id);
		return "Book Deleted...!";
	}
	
}
