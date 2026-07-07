package com.nt.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nt.model.Account;

@RestController
@RequestMapping("/api/account")
public class AccountController {

	@GetMapping("/get")
	public ResponseEntity<Account> getAccount(@RequestBody Account account){
		return new ResponseEntity("Transactions fetched"+ account,HttpStatus.OK);
	}
	
	@PostMapping("/add")
	public ResponseEntity<String> addAccount(){
		return new ResponseEntity("Transaction added successfully",HttpStatus.OK);
	}
	
	@PutMapping("/update/{id}")
	public ResponseEntity<Account> updateAccount(@PathVariable int id, @RequestBody Account account){
		return new ResponseEntity("Transaction updated successfully"+account,HttpStatus.OK);
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<Account> deleteAccount(@PathVariable int id){
		return new ResponseEntity("Transaction deleted successfully",HttpStatus.OK);
	}
}
