package com.AccountService.Service;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.AccountService.Entity.Account;
import com.AccountService.Repository.AccountRepo;

@Service
public class AccountService {

	@Autowired
    AccountRepo accountRepo;

	
	public List<Account> getAllAccounts() {
		return accountRepo.findAll();
	}


	public Account getAccountById(Long id) {
		
		return accountRepo.findById(id).orElseThrow();
	}

	public Account credit(Long accountId, BigDecimal amount) {
		
		Account account= accountRepo.findById(accountId).orElseThrow();
		
		if (amount.compareTo(BigDecimal.ZERO) <= 0) {
			throw new RuntimeException("Amount Should not be negative or Zero");
		}
		
		account.setBalance(account.getBalance().add(amount));
		
		return accountRepo.save(account);
	}
	
	public Account debit(Long accountId, BigDecimal amount) {
		
		if (amount.compareTo(BigDecimal.ZERO) <= 0) {
			throw new RuntimeException("Amount Should not be negative or Zero");
		}
		
		Account account= accountRepo.findById(accountId).orElseThrow();
		
		if (account.getBalance().compareTo(amount) < 0) {
			throw new RuntimeException("Insufficient Balance.");
		}
		
		account.setBalance(account.getBalance().subtract(amount));
		
		return accountRepo.save(account);
	}


	public Account addAccount(Account entity) {
		
		return accountRepo.save(entity);
	}

}
