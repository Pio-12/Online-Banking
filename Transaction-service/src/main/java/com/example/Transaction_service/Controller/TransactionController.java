package com.example.Transaction_service.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.Transaction_service.Entity.Transactions;
import com.example.Transaction_service.Service.TransactionService;

@RestController
@RequestMapping("/transactions")
public class TransactionController {
	@Autowired
	private TransactionService transactionService;
	@PostMapping("transfer")
	public Transactions transfer(@RequestParam String fromAccount, @RequestParam String toAccount, @RequestParam Double amount) {
		return transactionService.transfer(fromAccount, toAccount, amount);
	}

}
