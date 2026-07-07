package com.nt.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.entity.Book;
import com.nt.repository.BookRepository;

@Service
public class BookService {
	
	@Autowired
	private BookRepository repo;
	
	public Book addBook(Book book) {
		return repo.save(book);
	}
	
	public Book viewBookById(int id) {
		return repo.getById(id);
	}
	
	public List<Book> findAll() {
		return repo.findAll();
	}
	
	
	public Book updateBook(int id, Book book) {
		boolean existsById = repo.existsById(id);
		if(existsById) {
			return repo.save(book);
		}
		else {
			throw new RuntimeException("Id not matched");
		}
		
	}
	
	public void deleteBook(int id) {
		 repo.deleteById(id);
	}
}
