package com.nt.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nt.entity.Book;
import com.nt.service.BookService;

@RestController
@RequestMapping("/api/book")
@CrossOrigin(origins = "*")
public class BookController {

	@Autowired
	private BookService service;
	
	@PostMapping("/add")
	public Book insertbook(@RequestBody Book book) {
		return service.addBook(book);
	}
	
	@GetMapping("/view/{id}")
	public Book getBook(@PathVariable int id) {
		return service.viewBookById(id);
	}
	
	@GetMapping("/viewAll")
	public List<Book> getAll(){
		return service.findAll();
	}

	@PutMapping("/update/{id}")
	public Book modifyBook(@PathVariable int id,@RequestBody Book book) {
		return service.updateBook(id, book);
	}
	
	@DeleteMapping("/delete/{id}")
	public void deleteBook(@PathVariable int id,@RequestBody Book book) {
		service.deleteBook(id);
	}
}
