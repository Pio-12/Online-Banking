package com.example.Account_service.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Account_service.Entity.Accounts;
import com.example.Account_service.Repository.AccountsRepository;

@Service
public class AccountsService {
	@Autowired
	private AccountsRepository accountsRepository;
	
	public Accounts createAccount(String userId) {
		Accounts account = new Accounts();
		account.setUserId(userId.toString());
		account.setBalance(0.0);
		account.setAccountNumber("ACC" + System.currentTimeMillis());
		return accountsRepository.save(account);
	}
	public List<Accounts> getAccountByUserId(String userId) {
		return accountsRepository.findByUserId(userId);
	}
	public Accounts getAccountByAccountNumber(String accountNumber) {
		return accountsRepository.findByAccountNumber(accountNumber);
	}
	public Accounts updateBalance(String accountNumber, Double amount) {
		Accounts account = accountsRepository.findByAccountNumber(accountNumber);
		if(account==null) {
			throw new RuntimeException("Account not found");
		}
		if(account.getBalance() + amount < 0) {
			throw new RuntimeException("Insufficient balance");
		}
		account.setBalance(account.getBalance() + amount);
		
		return accountsRepository.save(account);
	}
	public void deleteAccount(String accountNumber) {
		Accounts account = accountsRepository.findByAccountNumber(accountNumber);
		if(account==null) {
			throw new RuntimeException("Account not found");
		}
		accountsRepository.delete(account);
	}
	public List<Accounts> getAllAccounts() {
		return accountsRepository.findAll();
	}

}
