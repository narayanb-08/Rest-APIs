package com.nt.model;

import lombok.Data;

@Data
public class Book {
	private Integer id;
	private String title;
	private String author;
	private Double price;
}
