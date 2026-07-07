package com.nt.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.entity.Product;
import com.nt.exception.CartItemNotFoundException;
import com.nt.repository.ProductRepository;

@Service
public class ProductService {

	@Autowired
	private ProductRepository repo;
	
	public Product addToCart(Product product) {
		return repo.save(product);
	}
	
	public List<Product> getFromCart() {
		return repo.findAll();
	}
	
	public Product findById(Integer id) throws CartItemNotFoundException {
		return repo.findById(id).orElseThrow(()->
			new CartItemNotFoundException("Item not Found in Cart :"+id));
		
		/*
		 * Optional<Product> byId = repo.findById(id); if(byId.isPresent()) { Product
		 * product2 = byId.get(); return product2; } else throw new
		 * CartItemNotFoundException("Item not Found in Cart :"+id);
		 */
	}
	
	public String updateCartById(Integer id,Product product) throws CartItemNotFoundException {
		Optional<Product> byId = repo.findById(id);
		if(byId.isPresent()) {
			Product product2 = byId.get();
			product2.setProductName(product.getProductName());
			product2.setQuantity(product.getQuantity());
			product2.setPrice(product.getPrice());
			product2.setCategory(product.getCategory());
			 repo.save(product2);
			return "Cart Updated Succesfully....";
		}
			throw new CartItemNotFoundException("Item not Found in Cart :"+id);
	
	}
	
	public String updateQuantity(Integer id,Product product) throws CartItemNotFoundException {
		Optional<Product> byId = repo.findById(id);
		if(byId.isPresent()) {
			Product product2 = byId.get();
			product2.setQuantity(product.getQuantity());
			repo.save(product2);
			return "Quantity updated Succesfully..";
		}
		else {
			throw new CartItemNotFoundException("product not Found in Cart with id: "+id);
		}
	}
	
	public void deleteFromCart(Integer id) {
		 repo.deleteById(id);
	}
}
