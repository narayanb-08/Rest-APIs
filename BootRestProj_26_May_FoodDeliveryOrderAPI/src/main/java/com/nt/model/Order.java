package com.nt.model;

import lombok.Data;

@Data
public class Order {
	private Integer id;
	private String customerName;
	private String item;
	private int quantity;
	private String address;
}
