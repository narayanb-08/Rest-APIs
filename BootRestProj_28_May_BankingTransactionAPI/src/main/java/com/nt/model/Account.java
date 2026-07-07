package com.nt.model;

import lombok.Data;

@Data
public class Account {
	private Long transactionId;
	private String accountholderName;
	private String transactionType;
	private Double amount;
}
