package com.AccountService.Entity;

import java.math.BigDecimal;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;



@Data
@Entity
public class Account {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	Long id;
	
	Long customerId;
	
	String number;
	
	@Enumerated(EnumType.STRING)
	AccountType type;
	
	BigDecimal balance;
	
	@Enumerated(EnumType.STRING)
	AccountStatus status;

}


















