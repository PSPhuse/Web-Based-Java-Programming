package com.example.librarymgmt.repo;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.example.librarymgmt.entity.Book;

import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;

@Repository
public class BookRepoImpl implements BookRepo {

	EntityManager theEntityManager;
	
	public BookRepoImpl(EntityManager theEntityManager)
	{
		this.theEntityManager = theEntityManager;
	}
	
	@Override
	@Transactional
	public void save(Book book) {
		theEntityManager.persist(book);
		
	}
	@Override
	public List<Book> getAllBook() {
		TypedQuery<Book> query = theEntityManager.createQuery("FROM Book",Book.class);
		return query.getResultList();
	}
	
	@Override
	public Book getById(Integer id) {
		TypedQuery<Book> query = theEntityManager.createQuery(
				"FROM Book where bookId = :id",Book.class);
		query.setParameter("id", id);
		return query.getSingleResult();
	}
	
	@Override
	@Transactional
	public int updateBookTitle(Integer id, String newTitle) {
	    Query query = theEntityManager.createQuery(
	        "UPDATE Book SET title = :newTitle WHERE bookId = :id"
	    );
	    query.setParameter("newTitle", newTitle);
	    query.setParameter("id", id);
	    return query.executeUpdate(); // returns the number of rows updated
	}

	@Override
	@Transactional
	public int deleteBookById(Integer id) {
	    Query query = theEntityManager.createQuery(
	        "DELETE FROM Book WHERE bookId = :id"
	    );
	    query.setParameter("id", id);
	    return query.executeUpdate(); // returns number of rows deleted (1 if found, 0 if not)
	}

}
