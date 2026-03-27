package com.example.Transaction_service.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Transaction_service.Entity.Transactions;
import com.example.Transaction_service.Repository.TransactionRepository;
import com.example.Transaction_service.feign.AccountClient;

@Service
public class TransactionService {
	@Autowired
	private TransactionRepository transactionRepository;
	@Autowired
	private AccountClient accountClient;
	
	public Transactions transfer(String fromAccount, String toAccount, Double amount) {
		// Update balances in account service
		accountClient.updateBalance(fromAccount, -amount);
		accountClient.updateBalance(toAccount, amount);
		
		// Save transaction record
		Transactions transaction = new Transactions();
		transaction.setFromAccount(fromAccount);
		transaction.setToAccount(toAccount);
		transaction.setAmount(amount);
		
		return transactionRepository.save(transaction);
	}

}
