package com.nt.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nt.model.Order;

@RestController
@RequestMapping("/api/order")
public class OrderController {

	@GetMapping("/get")
	public String getOrder() {
		return "Orders Fetched";
	}
	
	@PostMapping("/place")
	public String placeOrder(@RequestBody Order order) {
		return "Order palced successfully: "+order;
	}
	
	@PostMapping("/update/{id}")
	public String updateOrder(@PathVariable int id, @RequestBody Order order) {
		return "Order updated successfully: "+order;
	}
}
