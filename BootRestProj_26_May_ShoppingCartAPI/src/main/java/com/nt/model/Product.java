package com.nt.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class Product {
	
	private Integer pId;
	private String pName;
	private Integer quantity;
	private Double price;

}
