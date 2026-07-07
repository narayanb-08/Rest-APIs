package com.nt.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.nt.model.Product;

@RestController
public class ProductController {

	List<Product> products= new ArrayList<Product>();

	@GetMapping("/cart")
	public String getProduct() {
		products = List.of(new Product(101, "Laptop", 2, 50000.0), new Product(102, "Mobile", 1, 35000.0));

		return "Product Fetched: " + products;
	}

	@PostMapping("/add")
	public String addProduct(@RequestBody Product item) {
	
		products.add(item);
		return "Product Added";
	}

	@PostMapping("/update/{id}")
	public String updateProductDetails(@PathVariable int id, @RequestBody Product product) {
		System.out.println("inside update");
		if (product == null || id == 0) {
			return "Invalit Input";
		} else {
			for (Product p : products) {
				if (p.getPId() == id && !product.equals(null)) {

					p.setPId(product.getPId());
					p.setPName(product.getPName());
					p.setQuantity(product.getQuantity());
					p.setPrice(product.getPrice());
				} else {
					return "Not Updated";
				}
			}
			return "Data is Updated..";
		}

	}
}
