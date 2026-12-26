package com.AccountService.controller;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.AccountService.Entity.Account;
import com.AccountService.Service.AccountService;



/*
AccountService me bas itna chahiye:

Account create karna: customerId, account number, type, opening balance
Account aur balance dekhna
Customer ke saare accounts list karna
Debit aur Credit API
Balance kam ho to debit reject
Amount hamesha BigDecimal, negative amount reject
Account status: ACTIVE / BLOCKED
Swagger se API test, Actuator se health check
Debit/credit aur insufficient-balance ke tests

Customer ki details Account me copy mat karna, sirf customerId rakhna.
*/

@RestController
@RequestMapping("api/v1/accounts/")
public class AccountController {
	
	@Autowired
	AccountService accountService;
	
	@GetMapping
	public ResponseEntity<List<Account>> getAccounts() {
		
		List<Account> accounts=		accountService.getAllAccounts();
		
		return ResponseEntity.ok(accounts);
	}
	
	@GetMapping("{id}")
	public ResponseEntity<Account> getAccountById(@PathVariable String id) {
		
		Account account=		accountService.getAccountById(Long.valueOf(id));
		
		return ResponseEntity.ok(account);
	}
	
	@PostMapping
	public ResponseEntity<Account> addAccount(@RequestBody Account entity) {
		
		return ResponseEntity.ok(accountService.addAccount(entity));
	}
	
	
	@PostMapping("debit/{id}")
	public ResponseEntity<Account> debit(@PathVariable Long id, @RequestBody BigDecimal amount) {
		
		Account account=		accountService.debit(id, amount);
		
		return ResponseEntity.ok(account);
	}
	
	@PostMapping("credit/{id}")
	public ResponseEntity<Account> credit(@PathVariable Long id, @RequestBody BigDecimal amount) {
		
		Account account=		accountService.credit(id, amount);
		
		return ResponseEntity.ok(account);
	}
	

}



































