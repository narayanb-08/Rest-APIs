package com.nt.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.nt.model.Book;


@RestController
public class BookController {

	List<Book> books = new ArrayList<Book>();

	@GetMapping("/book")
	public List<Book> getMethodName() {
		books.forEach(System.out::println);
		return books;
	}

	@PostMapping("/add")
	public Book postMethodName(@RequestBody Book book) {
		books.add(book);
		System.out.println(book.toString());
		return book;
	}
	
	@PutMapping("/book/{id}")
	public Book updateBook(@PathVariable Integer id, @RequestBody Book book) {

	    for (Book b : books) {

	        if (b.getId().equals(id)) {

	            b.setAuthor(book.getAuthor());
	            b.setTitle(book.getTitle());
	            b.setPrice(book.getPrice());

	            return b;
	        }
	    }

	    // if id not found then add new book
	    books.add(book);

	    return book;
	}

}
