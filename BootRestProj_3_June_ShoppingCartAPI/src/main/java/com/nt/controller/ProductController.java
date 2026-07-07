package com.nt.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nt.entity.Product;
import com.nt.exception.CartItemNotFoundException;
import com.nt.service.ProductService;

@RestController
@RequestMapping("/api-product")
public class ProductController {

	@Autowired
	private ProductService service;
	
	@PostMapping("/add")
	public Product insertProduct(@RequestBody Product product) {
		return service.addToCart(product);
	}
	
	@GetMapping("/get/{id}")
	public Product getProductById(@PathVariable Integer id) throws CartItemNotFoundException {
		return service.findById(id);
	}
	
	@GetMapping("/getAll")
	public List<Product> getAllProducts(){
		return service.getFromCart();
	}
	
	@PutMapping("/update/{id}")
	public String modifyProduct(@PathVariable Integer id,@RequestBody Product product) throws CartItemNotFoundException {
		return service.updateCartById(id, product);
	}
	
	@PatchMapping("/updateQuantity/{id}")
	public String updateQuantityById(@PathVariable Integer id,@RequestBody Product product) throws CartItemNotFoundException {
		return service.updateQuantity(id, product);
	}
	
	@DeleteMapping("/delete/{id}")
	public void deletebyId(@PathVariable Integer id) {
		service.deleteFromCart(id);
	}
}
